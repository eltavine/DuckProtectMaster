package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class ASTLinkClassName extends ScriptValueNode {
    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        ((ASTRenameFilterParameter) object).setLinkClassName(this.getValue());
    }

    public ASTLinkClassName() {
        super(199);
    }
}
