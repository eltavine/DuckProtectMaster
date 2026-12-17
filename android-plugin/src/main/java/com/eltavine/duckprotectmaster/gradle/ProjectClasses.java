package com.eltavine.duckprotectmaster.gradle;

import org.gradle.api.GradleException;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;

import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.StringConcatFactory;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/** Only project classes enter the engine. Other entries are copied without resource rewriting. */
final class ProjectClasses {
    private final AndroidClassPolicy policy;
    private final Map<String, byte[]> program = new TreeMap<>();
    private final Map<String, byte[]> untouched = new TreeMap<>();
    final List<String> report = new ArrayList<>();
    private final List<String> rules = new ArrayList<>();

    ProjectClasses(AndroidClassPolicy policy) {
        this.policy = policy;
    }

    void directory(Path root) throws IOException {
        if (!Files.exists(root)) return;
        try (var files = Files.walk(root)) {
            for (Path file : files.filter(Files::isRegularFile).sorted().toList()) {
                add(root.relativize(file).toString().replace('\\', '/'), Files.readAllBytes(file));
            }
        }
    }

    void jar(Path path) throws IOException {
        try (ZipFile jar = new ZipFile(path.toFile())) {
            for (var entry : Collections.list(jar.entries())) {
                if (entry.isDirectory() || entry.getName().equalsIgnoreCase("META-INF/MANIFEST.MF")) continue;
                try (InputStream in = jar.getInputStream(entry)) {
                    add(entry.getName(), in.readAllBytes());
                }
            }
        }
    }

    private void add(String name, byte[] bytes) {
        if (name.startsWith("/") || name.contains("\\") || name.startsWith("../") || name.contains("/../")) {
            throw new GradleException("Invalid class archive entry " + name);
        }
        boolean isClass = name.endsWith(".class");
        if (program.containsKey(name) || untouched.containsKey(name)) {
            if (!isClass && Arrays.equals(untouched.get(name), bytes)) return;
            throw new GradleException("Duplicate project entry " + name);
        }
        if (isClass && !name.startsWith("META-INF/")) {
            var type = ClassContract.header(bytes);
            if (!name.equals(type.name + ".class")) throw new GradleException("Misplaced project class " + name);
            String reason = policy.skipReason(type);
            report.add((reason == null ? "process" : reason) + " " + name);
            if (reason == null) {
                program.put(name, bytes);
                return;
            }
        }
        untouched.put(name, bytes);
    }

    boolean prepare(Path dir) throws IOException {
        if (program.isEmpty()) return false;
        write(dir.resolve("input.jar"), program);
        write(dir.resolve("unchanged.jar"), untouched);
        // javac and kotlinc emit these bootstraps before D8 desugaring. Do not expose the host JDK as a platform.
        ClassWriter stub = new ClassWriter(0);
        String name = Type.getInternalName(StringConcatFactory.class);
        stub.visit(Opcodes.V1_8, Opcodes.ACC_PUBLIC | Opcodes.ACC_FINAL, name, null, "java/lang/Object", null);
        for (var method : StringConcatFactory.class.getDeclaredMethods()) {
            if (method.getName().equals("makeConcat") || method.getName().equals("makeConcatWithConstants")) {
                stub.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC | Opcodes.ACC_NATIVE,
                        method.getName(), Type.getMethodDescriptor(method), null, null).visitEnd();
            }
        }
        stub.visitEnd();
        write(dir.resolve("bootstraps.jar"), Map.of(name + ".class", stub.toByteArray()));
        return true;
    }

    void accept(Path path) throws IOException {
        try (ZipFile jar = new ZipFile(path.toFile())) {
            for (var entry : Collections.list(jar.entries())) {
                String name = entry.getName();
                if (!name.endsWith(".class")) continue;
                byte[] original = program.remove(name);
                if (original == null) throw new GradleException("Unexpected class after processing " + name);
                try (InputStream in = jar.getInputStream(entry)) {
                    byte[] bytes = in.readAllBytes();
                    ClassContract.verify(original, bytes, rules);
                    untouched.put(name, bytes);
                }
            }
        }
        if (!program.isEmpty()) throw new GradleException("Missing classes after processing " + program.keySet());
    }

    void publishRules(Path directory) throws IOException {
        int index = 0;
        for (var entry : untouched.entrySet()) {
            if (entry.getKey().startsWith("META-INF/proguard/")) {
                Files.write(directory.resolve("input-" + index++ + ".pro"), entry.getValue());
            }
        }
        Files.write(directory.resolve("duckprotect.pro"), rules);
    }

    void publish(Path output) throws IOException {
        write(output, untouched);
    }

    private static void write(Path path, Map<String, byte[]> entries) throws IOException {
        try (var jar = new ZipOutputStream(Files.newOutputStream(path))) {
            for (var entry : entries.entrySet()) {
                var zip = new ZipEntry(entry.getKey());
                zip.setTime(0);
                jar.putNextEntry(zip);
                jar.write(entry.getValue());
                jar.closeEntry();
            }
        }
    }
}
