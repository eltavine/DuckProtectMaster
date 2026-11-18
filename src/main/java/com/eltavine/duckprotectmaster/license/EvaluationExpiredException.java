package com.eltavine.duckprotectmaster.license;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectRuntimeException;

public class EvaluationExpiredException extends DuckProtectRuntimeException {
    public EvaluationExpiredException(String string) {
        super(string);
    }
}
