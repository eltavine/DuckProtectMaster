package com.eltavine.duckprotectmaster.exceptions;

public class DuplicateFieldException extends DuckProtectProcessingException {
    public DuplicateFieldException() {
        super("The class already has a field with this name and type");
    }
}
