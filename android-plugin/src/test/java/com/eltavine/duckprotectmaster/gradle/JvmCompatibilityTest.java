package com.eltavine.duckprotectmaster.gradle;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import javax.tools.ToolProvider;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;

import static org.junit.jupiter.api.Assertions.*;

class JvmCompatibilityTest {
    @Test
    void jvmScriptStillRenamesClassesAndRetainsParameterAnnotations(@TempDir Path dir) throws Exception {
        copyResource("/duckprotect-engine.jar", dir.resolve("engine.jar"));
        copyResource("/jvm/Main.java", dir.resolve("Main.java"));
        copyResource("/jvm/case.dps", dir.resolve("case.dps"));
        Files.createFile(dir.resolve("defaultExclude.txt"));
        Files.createDirectory(dir.resolve("out"));
        Path classes = Files.createDirectory(dir.resolve("classes"));
        assertEquals(0, ToolProvider.getSystemJavaCompiler().run(null, null, null, "--release", "8", "-parameters",
                "-Xlint:-options", "-d", classes.toString(), dir.resolve("Main.java").toString()));
        try (var jar = new JarOutputStream(Files.newOutputStream(dir.resolve("before.jar")));
             var inputs = Files.walk(classes)) {
            for (Path file : inputs.filter(Files::isRegularFile).toList()) {
                jar.putNextEntry(new JarEntry(classes.relativize(file).toString().replace('\\', '/')));
                Files.copy(file, jar);
                jar.closeEntry();
            }
        }
        run(dir, "-jar", "engine.jar", "case.dps");
        try (var result = new JarFile(dir.resolve("out/before.jar").toFile())) {
            assertNotNull(result.getEntry("example/Main.class"));
            assertNull(result.getEntry("example/Worker.class"));
        }
        run(dir, "-cp", "out/before.jar", "example.Main");
    }

    @Test
    void androidCannotFallBackToTheHostJdk(@TempDir Path dir) throws Exception {
        copyResource("/duckprotect-engine.jar", dir.resolve("engine.jar"));
        Files.writeString(dir.resolve("libraries.txt"), Files.createDirectory(dir.resolve("empty")).toString());
        var process = java(dir, "-cp", "engine.jar", "com.eltavine.duckprotectmaster.AndroidPreprocessor",
                "21", "35", "true", "false", "false");
        assertNotEquals(0, process.exitValue());
        assertTrue(Files.readString(dir.resolve("console.log")).contains("Missing java/lang/Object in Android boot classpath"));
    }

    private void copyResource(String name, Path target) throws IOException {
        try (var input = getClass().getResourceAsStream(name)) {
            assertNotNull(input, name);
            Files.copy(input, target);
        }
    }

    private void run(Path dir, String... args) throws Exception {
        assertEquals(0, java(dir, args).exitValue(), Files.readString(dir.resolve("console.log")));
    }

    private Process java(Path dir, String... args) throws Exception {
        var builder = new ProcessBuilder(Path.of(System.getProperty("java.home"), "bin", "java").toString(),
                "-Djava.awt.headless=true", "-Xverify:all");
        builder.command().addAll(java.util.List.of(args));
        var process = builder.directory(dir.toFile()).redirectErrorStream(true)
                .redirectOutput(dir.resolve("console.log").toFile()).start();
        if (!process.waitFor(60, TimeUnit.SECONDS)) {
            process.destroyForcibly();
            fail("JVM process timed out");
        }
        return process;
    }
}
