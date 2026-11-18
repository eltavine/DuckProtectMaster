package com.eltavine.duckprotectmaster;

import com.sun.kvem.environment.Obfuscator;
import com.eltavine.duckprotectmaster.engine.WtkPluginConstants;
import com.eltavine.duckprotectmaster.engine.DuckProtectApiBase;
import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.io.File;

public class DuckProtectWtkPlugin extends WtkPluginConstants implements Obfuscator {
    public File jadFile;

    public void run(File file1, String string3, String string4, String string, String string1, String string2, String string5) {
        try {
            DuckProtectApiBase.run(this.jadFile, string, file1, string2, string1);
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    public void createScriptFile(File file1, File file2) {
        this.jadFile = file1;
        if (this.jadFile == null) {
            throw new IllegalArgumentException("DuckProtect: Null JAD file.");
        }

        if (!this.jadFile.exists()) {
            throw new IllegalArgumentException("DuckProtect: JAD file '" + this.jadFile.getAbsolutePath() + "' does not exist.");
        }
    }
}
