package com.eltavine.duckprotectmaster.gradle;

import com.android.build.api.artifact.ScopedArtifact;
import com.android.build.api.dsl.CommonExtension;
import com.android.build.api.variant.AndroidComponentsExtension;
import com.android.build.api.variant.ScopedArtifacts;
import org.gradle.api.GradleException;
import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.gradle.api.tasks.TaskProvider;

public final class DuckProtectPlugin implements Plugin<Project> {
    @Override
    public void apply(Project project) {
        var options = project.getExtensions().create("duckProtect", DuckProtectExtension.class);
        project.getPluginManager().withPlugin("com.android.application", p -> register(project, options));
        project.getPluginManager().withPlugin("com.android.library", p -> register(project, options));
    }

    private void register(Project project, DuckProtectExtension options) {
        AndroidComponentsExtension<?, ?, ?> components = project.getExtensions().getByType(AndroidComponentsExtension.class);
        CommonExtension<?, ?, ?, ?, ?, ?> android = project.getExtensions().getByType(CommonExtension.class);
        components.onVariants(components.selector().all(), variant -> {
            if (!options.getEnabled().get() || !options.getBuildTypes().get().contains(variant.getBuildType())) return;
            if (!options.getStrings().get() && !options.getNumbers().get() && !options.getFlow().get()) return;
            Integer sdk = android.getCompileSdk();
            int min = variant.getMinSdk().getApiLevel();
            if (sdk == null || min < 21 || sdk < min) {
                throw new GradleException("DuckProtect requires a numeric compileSdk >= minSdk >= 21");
            }
            String name = variant.getName();
            String taskName = "duckProtect" + Character.toUpperCase(name.charAt(0)) + name.substring(1);
            var boot = components.getSdkComponents().getBootClasspath();
            var libraries = variant.getCompileClasspath();
            var files = project.getLayout().getBuildDirectory().dir("intermediates/duckprotect/" + name);
            TaskProvider<DuckProtectTask> task = project.getTasks().register(taskName, DuckProtectTask.class, t -> {
                t.getCompileSdk().set(sdk);
                t.getMinSdk().set(min);
                t.getBootClasspath().from(boot);
                t.getLibraries().from(libraries);
                t.getStrings().set(options.getStrings());
                t.getNumbers().set(options.getNumbers());
                t.getFlow().set(options.getFlow());
                t.getExcludes().set(options.getExcludes());
                t.getReport().set(files.map(d -> d.file("classes.txt")));
            });
            var artifacts = variant.getArtifacts().forScope(ScopedArtifacts.Scope.PROJECT).use(task);
            artifacts.toTransform(ScopedArtifact.CLASSES.INSTANCE, DuckProtectTask::getJars,
                    DuckProtectTask::getDirectories, DuckProtectTask::getOutput);
            // AGP collects generated ProGuard rules from class directories, including library consumers.
            artifacts.toAppend(ScopedArtifact.CLASSES.INSTANCE, DuckProtectTask::getGeneratedRules);
        });
    }
}
