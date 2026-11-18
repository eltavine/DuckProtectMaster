package com.eltavine.duckprotectmaster.obfuscator.references;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectProcessingException;

public class ReferenceObfuscationException extends DuckProtectProcessingException {
    public ReferenceObfuscationException(String string, Throwable throwable) {
        super(string, throwable);
    }
}
