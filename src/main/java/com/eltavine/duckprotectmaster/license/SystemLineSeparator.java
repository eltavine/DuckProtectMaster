package com.eltavine.duckprotectmaster.license;

public abstract class SystemLineSeparator {
    static {
        System.getProperty("line.separator", "\n");
    }
}
