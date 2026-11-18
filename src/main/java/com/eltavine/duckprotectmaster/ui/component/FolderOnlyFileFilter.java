package com.eltavine.duckprotectmaster.ui.component;

import java.io.File;

public class FolderOnlyFileFilter extends DuckProtectFileFilter {
    public static String description = "Only Folders";

    @Override
    public boolean accept(File file1) {
        return file1.isDirectory();
    }

    @Override
    public String getDescription() {
        return description;
    }
}
