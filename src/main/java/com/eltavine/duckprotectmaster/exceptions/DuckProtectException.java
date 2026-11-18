package com.eltavine.duckprotectmaster.exceptions;

public class DuckProtectException extends Exception {
    private static String buildTag;

    public DuckProtectException(String string) {
        super(string);
    }

    public static String getBuildTag_String() {
        return buildTag;
    }

    public DuckProtectException(String string, Throwable throwable) {
        super(string, throwable);
    }

    public static void setBuildTag_v() {
        buildTag = "f18Lpc";
    }

    static {
        if (getBuildTag_String() == null) {
            setBuildTag_v();
        }
    }
}
