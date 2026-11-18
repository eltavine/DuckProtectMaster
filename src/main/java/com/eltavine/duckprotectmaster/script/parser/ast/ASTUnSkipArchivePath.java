package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptNode;

import java.io.IOException;

public class ASTUnSkipArchivePath extends ScriptValueNode {
    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        if (this.jjtGetNumChildren() == 1) {
            DuckProtectScriptNode duckprotectScriptNode = this.jjtGetChild(0);
            if (duckprotectScriptNode instanceof DuckProtectScriptASTStringLiteral) {
                DuckProtectScriptASTStringLiteral duckprotectScriptASTStringLiteral = (DuckProtectScriptASTStringLiteral) duckprotectScriptNode;
                this.value = duckprotectScriptASTStringLiteral.getValue();
            }
        }
    }

    public ASTUnSkipArchivePath() {
        super(5);
    }
}
