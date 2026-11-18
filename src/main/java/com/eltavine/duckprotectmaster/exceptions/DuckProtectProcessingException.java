package com.eltavine.duckprotectmaster.exceptions;

public class DuckProtectProcessingException extends DuckProtectException {
    private static String buildTag;

    public static void setBuildTag() {
        buildTag = "LblUN";
    }

    public DuckProtectProcessingException(String string) {
        super(string);
    }

    public static String getBuildTag() {
        return buildTag;
    }

    public DuckProtectProcessingException(String string, Throwable throwable) {
        super(string, throwable);
    }

    static {
        if (getBuildTag() != null) {
            setBuildTag();
        }
    }
}
