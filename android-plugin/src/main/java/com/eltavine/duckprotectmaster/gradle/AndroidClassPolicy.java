package com.eltavine.duckprotectmaster.gradle;

import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

import java.util.List;
import java.util.Set;

/** Leave a whole class untouched if any of its methods uses a compiler-managed calling convention. */
final class AndroidClassPolicy {
    private final Set<String> excludes;

    AndroidClassPolicy(Set<String> excludes) {
        this.excludes = excludes;
    }

    String skipReason(ClassNode type) {
        String name = type.name.replace('/', '.');
        for (String pattern : excludes) {
            if (pattern.endsWith(".*") ? name.startsWith(pattern.substring(0, pattern.length() - 1))
                    : name.equals(pattern) || name.startsWith(pattern + "$")) return "excluded";
        }
        String simple = name.substring(name.lastIndexOf('.') + 1);
        if (simple.equals("R") || simple.startsWith("R$") || simple.equals("BuildConfig")
                || simple.equals("Manifest") || simple.startsWith("Manifest$")) return "android-generated";
        if ((type.access & (Opcodes.ACC_INTERFACE | Opcodes.ACC_ENUM | Opcodes.ACC_RECORD | Opcodes.ACC_MODULE)) != 0)
            return "structural";
        if (simple.contains("$$serializer") || simple.endsWith("JsonAdapter") || simple.contains("_Impl")
                || simple.startsWith("Dagger") || simple.startsWith("Hilt_") || simple.contains("_Hilt")
                || simple.contains("_Factory") || simple.contains("_MembersInjector") || simple.contains("_Provide")
                || type.name.startsWith("hilt_aggregated_deps/") || type.name.startsWith("dagger/hilt/")
                || simple.startsWith("ComposableSingletons$") || simple.endsWith("$DefaultImpls")) return "generated";
        if (type.superName != null && type.superName.startsWith("kotlin/coroutines/jvm/internal/")) return "coroutine";
        for (MethodNode method : type.methods) {
            if (method.desc.contains("Lkotlin/coroutines/Continuation;") || method.name.equals("invokeSuspend")) return "coroutine";
            if (method.desc.contains("Landroidx/compose/runtime/Composer;") || composable(method.visibleAnnotations)
                    || composable(method.invisibleAnnotations)) return "compose";
        }
        return null;
    }

    private static boolean composable(List<AnnotationNode> annotations) {
        return annotations != null && annotations.stream().anyMatch(a -> a.desc.equals("Landroidx/compose/runtime/Composable;"));
    }
}
