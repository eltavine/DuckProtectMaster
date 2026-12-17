package com.eltavine.duckprotectmaster;

import com.eltavine.duckprotectmaster.config.AndroidTargetConfig;
import com.eltavine.duckprotectmaster.util.ObservableHolder;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/** Entry point for a single variant in its own working directory and JVM. */
public final class AndroidPreprocessor {
    private AndroidPreprocessor() {}

    public static void main(String[] args) throws Exception {
        if (args.length != 5) {
            throw new IllegalArgumentException("Expected minSdk compileSdk strings numbers flow");
        }
        List<String> paths = Files.readAllLines(Paths.get("libraries.txt"), StandardCharsets.UTF_8);
        AndroidTargetConfig target = new AndroidTargetConfig(Integer.parseInt(args[0]), Integer.parseInt(args[1]),
                String.join(File.pathSeparator, paths));
        String numbers = mode(args[3], "normal");
        String script = "open \"input.jar\";\n"
                + "exclude *.^* and *.* * and *.* *(*);\n"
                + "obfuscate obfuscateFlow=" + mode(args[4], "light")
                + " encryptStringLiterals=" + mode(args[2], "normal")
                + " encryptIntegerConstants=" + numbers + " encryptLongConstants=" + numbers
                + " methodParameterChanges=none obfuscateParameters=none obfuscateReferences=none"
                + " autoReflectionHandling=none exceptionObfuscation=none"
                + " lineNumbers=keep localVariables=keep methodParameters=keep"
                + " keepInnerClassInfo=true keepGenericsInfo=true randomize=false;\n"
                + "saveAll \"out\";\n";
        Files.createDirectories(Paths.get("out"));
        Files.write(Paths.get("android.dps"), script.getBytes(StandardCharsets.US_ASCII));
        // The JVM default exclusions reference Java EE types absent from the Android boot classpath.
        Files.write(Paths.get("defaultExclude.txt"), new byte[0]);
        new DuckProtectMaster(new String[]{"android.dps"}, new ObservableHolder(), target);
    }

    private static String mode(String value, String enabled) {
        if ("true".equals(value)) return enabled;
        if ("false".equals(value)) return "none";
        throw new IllegalArgumentException("Invalid Android feature flag " + value);
    }
}
