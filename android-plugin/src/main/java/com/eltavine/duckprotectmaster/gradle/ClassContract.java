package com.eltavine.duckprotectmaster.gradle;

import org.gradle.api.GradleException;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;

import java.util.*;
import java.util.stream.Collectors;

/** Check the boundary with R8 before publishing a transformed class. */
final class ClassContract {
    static ClassNode header(byte[] bytes) {
        ClassNode type = new ClassNode();
        new ClassReader(bytes).accept(type, ClassReader.SKIP_CODE | ClassReader.SKIP_FRAMES | ClassReader.SKIP_DEBUG);
        return type;
    }

    private static ClassNode read(byte[] bytes) {
        ClassNode type = new ClassNode();
        new ClassReader(bytes).accept(type, 0);
        return type;
    }

    static void verify(byte[] original, byte[] result, List<String> rules) {
        ClassNode before = read(original);
        ClassNode after = read(result);
        if (!before.name.equals(after.name) || before.version != after.version || before.access != after.access
                || !Objects.equals(before.signature, after.signature) || !Objects.equals(before.superName, after.superName)
                || !Objects.equals(before.sourceFile, after.sourceFile) || !Objects.equals(before.sourceDebug, after.sourceDebug)
                || !before.interfaces.equals(after.interfaces) || !Objects.equals(metadata(before), metadata(after))) {
            throw new GradleException("Class contract or kotlin.Metadata changed in " + before.name);
        }
        Set<String> fields = new HashSet<>();
        for (FieldNode field : after.fields) fields.add(field.name + ':' + field.desc + ':' + field.signature + ':' + field.access);
        for (FieldNode field : before.fields) {
            if (!fields.contains(field.name + ':' + field.desc + ':' + field.signature + ':' + field.access)) {
                throw new GradleException("Changed field " + before.name + "." + field.name);
            }
        }
        Map<String, MethodNode> methods = new LinkedHashMap<>();
        for (MethodNode m : after.methods) methods.put(m.name + m.desc, m);
        for (MethodNode m : before.methods) {
            MethodNode output = methods.remove(m.name + m.desc);
            if (output == null || output.access != m.access || !Objects.equals(output.signature, m.signature)) {
                throw new GradleException("Changed method " + before.name + "." + m.name + m.desc);
            }
            checkCalls(before.name, output, calls(m));
        }
        for (MethodNode helper : methods.values()) {
            checkCalls(before.name, helper, Map.of());
            if (helper.name.startsWith("<") || (helper.access & Opcodes.ACC_STATIC) == 0) continue;
            String args = Arrays.stream(Type.getArgumentTypes(helper.desc)).map(Type::getClassName).collect(Collectors.joining(","));
            rules.add("-keepclassmembers,allowobfuscation class " + after.name.replace('/', '.') + " { static "
                    + Type.getReturnType(helper.desc).getClassName() + " " + helper.name + "(" + args + "); }");
        }
    }

    private static List<Object> metadata(ClassNode node) {
        if (node.visibleAnnotations != null) {
            for (AnnotationNode annotation : node.visibleAnnotations) {
                if (annotation.desc.equals("Lkotlin/Metadata;")) return annotation.values == null ? List.of() : annotation.values;
            }
        }
        return null;
    }

    private static void checkCalls(String owner, MethodNode method, Map<String, Integer> allowed) {
        calls(method).forEach((call, count) -> {
            if (count > allowed.getOrDefault(call, 0)) {
                throw new GradleException("Unexpected Android bytecode in " + owner + "." + method.name + ": " + call);
            }
        });
    }

    private static Map<String, Integer> calls(MethodNode method) {
        Map<String, Integer> calls = new HashMap<>();
        for (AbstractInsnNode insn : method.instructions) {
            if (insn instanceof InvokeDynamicInsnNode indy) {
                calls.merge(indy.name + indy.desc + indy.bsm + Arrays.deepToString(indy.bsmArgs), 1, Integer::sum);
            } else if (insn instanceof MethodInsnNode m && (m.owner.startsWith("java/lang/invoke/")
                    || m.owner.equals("java/lang/Thread") && m.name.equals("threadId"))) {
                calls.merge(m.owner + "." + m.name + m.desc, 1, Integer::sum);
            }
        }
        return calls;
    }
}
