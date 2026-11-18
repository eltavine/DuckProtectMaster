package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class DuckProtectScriptASTType extends ScriptValueNode {
    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        ((DuckProtectScriptASTQualifiedType) super.parent).addNamePart(this.getValue());
    }

    public DuckProtectScriptASTType() {
        super(218);
    }
}
