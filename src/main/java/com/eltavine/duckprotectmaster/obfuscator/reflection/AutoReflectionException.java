package com.eltavine.duckprotectmaster.obfuscator.reflection;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectProcessingException;

public class AutoReflectionException extends DuckProtectProcessingException {
    public AutoReflectionException(String string, Throwable throwable) {
        super(string, throwable);
    }
}
