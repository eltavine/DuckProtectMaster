package com.eltavine.duckprotectmaster.ui.component;

import com.eltavine.duckprotectmaster.archive.DuckProtectFileUtils;

import java.io.File;

public class ArchiveAndFolderFileFilter extends DuckProtectFileFilter {
    public static String description = "Folders and Java archive files";

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public boolean accept(File file1) {
        return file1.isDirectory() ? true : DuckProtectFileUtils.isKnownArchiveName(file1.getName());
    }
}
