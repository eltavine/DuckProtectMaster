package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class ASTIntegerLiteral extends ScriptValueNode {
    public ASTIntegerLiteral() {
        super(219);
    }

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
    }
}
