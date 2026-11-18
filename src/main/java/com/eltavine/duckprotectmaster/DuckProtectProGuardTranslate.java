package com.eltavine.duckprotectmaster;

import com.eltavine.duckprotectmaster.archive.TempFileManager;
import com.eltavine.duckprotectmaster.archive.DuckProtectFileUtils;
import com.eltavine.duckprotectmaster.proguard.ProGuardInputTranslator;
import com.eltavine.duckprotectmaster.proguard.ProGuardTranslateConstants;
import com.eltavine.duckprotectmaster.util.ObservableHolder;
import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.io.File;
import java.io.PrintStream;
import java.util.Properties;

public class DuckProtectProGuardTranslate extends ProGuardTranslateConstants {
    public static void main(String[] strings) {
        try {
            if (strings.length != 2) {
                System.out.println("Usage: java com.eltavine.duckprotectmaster.DuckProtectProGuardTranslate <proguardConfigFileName> <outputFileName>");
                System.exit(1);
            }

            File file1 = new File(strings[0]);
            File file2 = new File(strings[1]);
            PrintStream printStream;
            if (file1.exists()) {
                if (!file1.isDirectory()) {
                    if (file2.isDirectory()) {
                        System.out.println("File '" + file2.getAbsolutePath() + "' is a directory");
                        return;
                    }

                    String string = ProGuardInputTranslator.translateToDuckProtectScript(DuckProtectFileUtils.readFileAsString(file1), new Properties());
                    ObservableHolder observableHolder = new ObservableHolder();
                    DuckProtectFileUtils.writeStringToFile(string, file2, observableHolder);
                    if (observableHolder.isValueNull()) {
                        System.out.println("Translated contents of '" + file1.getAbsolutePath() + "' written to '" + file2.getAbsolutePath() + "'");
                    } else {
                        System.out.println("ERROR: '" + (String) observableHolder.getValue() + "'");
                    }

                    return;
                }

                printStream = System.out;
            } else {
                printStream = System.out;
            }

            printStream.println("File '" + file1.getAbsolutePath() + "' doesn't exist or is a directory");
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    public void close() {
        TempFileManager.deleteStaleTempFiles();
    }

    public String getTranslatedStackTrace(String string) {
        try {
            return ProGuardInputTranslator.translateToDuckProtectScript(string, new Properties());
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }
}
