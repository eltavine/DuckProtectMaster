package com.eltavine.duckprotectmaster.license;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectRuntimeException;

public class LicenseExpiredException extends DuckProtectRuntimeException {
    public LicenseExpiredException(String string) {
        super(string);
    }
}
