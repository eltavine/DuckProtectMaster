package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class ASTJarQualifier extends DuckProtectScriptSimpleNode {
    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        this.jjtGetNumChildren();
        String string = ((DuckProtectScriptASTStringLiteral) this.jjtGetChild(0)).getValue();
        ((ASTRenameFilterParameter) object).setArchivePathPattern(string);
    }

    public ASTJarQualifier() {
        super(188);
    }
}
