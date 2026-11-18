package com.eltavine.duckprotectmaster.ui.component;

import com.eltavine.duckprotectmaster.archive.DuckProtectFileUtils;

import java.io.File;

public class JadXmlFileFilter extends DuckProtectFileFilter {
    public static String description = "Folders, archives, 'jad' & 'xml' files";

    @Override
    public boolean accept(File file1) {
        String string = file1.getName().toLowerCase();
        if (file1.isDirectory()) {
            return true;
        } else if (DuckProtectFileUtils.isKnownArchiveName(file1.getName())) {
            return true;
        } else {
            return string.endsWith(".jad") ? true : DuckProtectFileUtils.isXmlFileName(string);
        }
    }

    @Override
    public String getDescription() {
        return description;
    }
}
