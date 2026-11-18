package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class ASTReferencingAnnotationComponentName extends ScriptValueNode {
    public ASTReferencingAnnotationComponentName() {
        super(180);
    }

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        ((ASTRenameFilterParameter) object).setReferencingAnnotationComponent(this.value);
    }
}
