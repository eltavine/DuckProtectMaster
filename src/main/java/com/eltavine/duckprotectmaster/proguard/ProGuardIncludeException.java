package com.eltavine.duckprotectmaster.proguard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

public class ProGuardIncludeException extends DuckProtectException {
    public ProGuardIncludeException(String string) {
        super(string);
    }
}
