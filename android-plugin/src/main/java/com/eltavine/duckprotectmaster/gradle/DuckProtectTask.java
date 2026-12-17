package com.eltavine.duckprotectmaster.gradle;

import org.gradle.api.DefaultTask;
import org.gradle.api.GradleException;
import org.gradle.api.file.*;
import org.gradle.api.provider.ListProperty;
import org.gradle.api.provider.Property;
import org.gradle.api.provider.SetProperty;
import org.gradle.api.tasks.*;
import org.gradle.process.ExecOperations;
import org.gradle.work.DisableCachingByDefault;

import javax.inject.Inject;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@DisableCachingByDefault(because = "The JVM engine may randomize constants")
public abstract class DuckProtectTask extends DefaultTask {
    @InputFiles @PathSensitive(PathSensitivity.RELATIVE) public abstract ListProperty<RegularFile> getJars();
    @InputFiles @PathSensitive(PathSensitivity.RELATIVE) public abstract ListProperty<Directory> getDirectories();
    @Classpath public abstract ConfigurableFileCollection getBootClasspath();
    @Classpath public abstract ConfigurableFileCollection getLibraries();
    @Input public abstract Property<Integer> getMinSdk();
    @Input public abstract Property<Integer> getCompileSdk();
    @Input public abstract Property<Boolean> getStrings();
    @Input public abstract Property<Boolean> getNumbers();
    @Input public abstract Property<Boolean> getFlow();
    @Input public abstract SetProperty<String> getExcludes();
    @OutputFile public abstract RegularFileProperty getOutput();
    @OutputDirectory public abstract DirectoryProperty getGeneratedRules();
    @OutputFile public abstract RegularFileProperty getReport();
    @Inject protected abstract ExecOperations getExec();
    @Inject protected abstract FileSystemOperations getFiles();

    @TaskAction
    public void transform() throws IOException {
        Path dir = getTemporaryDir().toPath().resolve("engine");
        getFiles().delete(spec -> spec.delete(dir));
        Files.createDirectories(dir);
        ProjectClasses classes = new ProjectClasses(new AndroidClassPolicy(getExcludes().get()));
        for (RegularFile jar : getJars().get()) classes.jar(jar.getAsFile().toPath());
        for (Directory root : getDirectories().get()) classes.directory(root.getAsFile().toPath());
        if (classes.prepare(dir)) {
            runEngine(dir);
            classes.accept(dir.resolve("out/input.jar"));
        }
        Path generated = getGeneratedRules().get().getAsFile().toPath();
        getFiles().delete(spec -> spec.delete(generated));
        classes.publishRules(Files.createDirectories(generated.resolve("META-INF/proguard")));
        Files.write(getReport().get().getAsFile().toPath(), classes.report);
        classes.publish(getOutput().get().getAsFile().toPath());
    }

    private void runEngine(Path dir) throws IOException {
        Path engine = dir.resolve("engine.jar");
        try (var stream = DuckProtectTask.class.getResourceAsStream("/duckprotect-engine.jar")) {
            if (stream == null) throw new GradleException("Missing bundled DuckProtect engine");
            Files.copy(stream, engine);
        }
        List<String> paths = new ArrayList<>();
        for (File file : getBootClasspath()) paths.add(file.getAbsolutePath());
        if (paths.isEmpty()) throw new GradleException("Missing Android boot classpath");
        paths.add(dir.resolve("bootstraps.jar").toString());
        paths.add(dir.resolve("unchanged.jar").toString());
        // Some AGP variants also put the module's Kotlin output on their javac classpath.
        var projectRoots = new java.util.HashSet<File>();
        getJars().get().forEach(jar -> projectRoots.add(jar.getAsFile()));
        getDirectories().get().forEach(root -> projectRoots.add(root.getAsFile()));
        for (File file : getLibraries()) {
            if (file.exists() && !projectRoots.contains(file)) paths.add(file.getAbsolutePath());
        }
        Files.write(dir.resolve("libraries.txt"), paths);
        getExec().javaexec(exec -> {
            exec.workingDir(dir);
            exec.classpath(engine.toFile());
            exec.getMainClass().set("com.eltavine.duckprotectmaster.AndroidPreprocessor");
            exec.jvmArgs("-Djava.awt.headless=true", "-Dfile.encoding=UTF-8", "-Djava.io.tmpdir=" + dir);
            exec.args(getMinSdk().get(), getCompileSdk().get(), getStrings().get(), getNumbers().get(), getFlow().get());
        });
    }
}
