package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class ASTLinkMethodName extends ScriptValueNode {
    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        ((ASTLinkMethodSignature) object).setLinkMethodName(this.getValue());
    }

    public ASTLinkMethodName() {
        super(208);
    }
}
