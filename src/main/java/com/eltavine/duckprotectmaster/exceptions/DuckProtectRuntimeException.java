package com.eltavine.duckprotectmaster.exceptions;

public class DuckProtectRuntimeException extends RuntimeException {
    public DuckProtectRuntimeException(String string) {
        super(string);
    }

    public DuckProtectRuntimeException(String string, Throwable throwable) {
        super(string, throwable);
    }
}
