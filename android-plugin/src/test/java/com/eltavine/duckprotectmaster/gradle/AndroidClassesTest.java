package com.eltavine.duckprotectmaster.gradle;

import org.gradle.api.GradleException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.zip.ZipFile;

import static org.junit.jupiter.api.Assertions.*;

class AndroidClassesTest {
    private final AndroidClassPolicy policy = new AndroidClassPolicy(Set.of("app.Keep", "lib.external.*"));

    @ParameterizedTest
    @ValueSource(strings = {"app/R$id", "app/BuildConfig", "app/Message$$serializer", "app/Database_Impl",
            "app/DaggerComponent", "app/Hilt_Home", "app/ItemJsonAdapter", "app/Home_Factory", "app/Keep$Inner",
            "lib/external/sub/Widget"})
    void skipsManagedClasses(String name) {
        assertNotNull(policy.skipReason(ClassContract.header(fixture(name, "input", false))));
    }

    @Test
    void detectsCompilerConventionsIndependentlyOfNames() {
        ClassNode type = ClassContract.header(fixture("app/KeepAlive", "input", false));
        assertNull(policy.skipReason(type));
        MethodNode method = type.methods.get(0);
        method.invisibleAnnotations = List.of(new AnnotationNode("Landroidx/compose/runtime/Composable;"));
        assertEquals("compose", policy.skipReason(type));
        method.invisibleAnnotations = null;
        method.desc = "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;";
        assertEquals("coroutine", policy.skipReason(type));
    }

    @Test
    void refusesMetadataChangesAndUnsupportedApiIntroductions() {
        byte[] input = fixture("app/Test", "input", false);
        assertDoesNotThrow(() -> ClassContract.verify(input, input, new ArrayList<>()));
        assertThrows(GradleException.class, () -> ClassContract.verify(input,
                fixture("app/Test", "modified", false), new ArrayList<>()));
        assertThrows(GradleException.class, () -> ClassContract.verify(input,
                fixture("app/Test", "input", true), new ArrayList<>()));
    }

    @Test
    void preservesExcludedClassesResourcesAndGeneratedRules(@TempDir Path temp) throws IOException {
        Path root = Files.createDirectories(temp.resolve("classes"));
        Path app = Files.createDirectories(root.resolve("app"));
        byte[] original = fixture("app/Keep", "input", false);
        Files.write(app.resolve("Keep.class"), original);
        Files.writeString(Files.createDirectories(root.resolve("META-INF/proguard")).resolve("sample.pro"), "-keep class app.Keep");
        Files.writeString(root.resolve("META-INF/sample.kotlin_module"), "module");
        ProjectClasses classes = new ProjectClasses(policy);
        classes.directory(root);
        assertFalse(classes.prepare(temp));
        classes.publishRules(temp);
        assertEquals("-keep class app.Keep", Files.readString(temp.resolve("input-0.pro")));
        Path jar = temp.resolve("output.jar");
        classes.publish(jar);
        try (var output = new ZipFile(jar.toFile())) {
            assertArrayEquals(original, output.getInputStream(output.getEntry("app/Keep.class")).readAllBytes());
            assertNotNull(output.getEntry("META-INF/sample.kotlin_module"));
            assertNull(output.getEntry("java/lang/invoke/StringConcatFactory.class"));
        }
        assertThrows(GradleException.class, () -> classes.jar(jar));
    }

    private static byte[] fixture(String name, String value, boolean threadId) {
        var cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        cw.visit(Opcodes.V17, Opcodes.ACC_PUBLIC, name, null, "java/lang/Object", null);
        var metadata = cw.visitAnnotation("Lkotlin/Metadata;", true);
        var data = metadata.visitArray("d2");
        data.visit(null, value);
        data.visitEnd();
        metadata.visitEnd();
        var method = cw.visitMethod(Opcodes.ACC_PUBLIC | Opcodes.ACC_STATIC, "read", "()J", null, null);
        method.visitCode();
        method.visitMethodInsn(Opcodes.INVOKESTATIC, "java/lang/Thread", "currentThread", "()Ljava/lang/Thread;", false);
        method.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/lang/Thread", threadId ? "threadId" : "getId", "()J", false);
        method.visitInsn(Opcodes.LRETURN);
        method.visitMaxs(0, 0);
        method.visitEnd();
        cw.visitEnd();
        return cw.toByteArray();
    }
}
