package com.eltavine.duckprotectmaster.changelog.parser.ast;

import com.eltavine.duckprotectmaster.changelog.AbstractChangeLog;
import com.eltavine.duckprotectmaster.changelog.parser.ChangeLogNode;
import com.eltavine.duckprotectmaster.changelog.parser.ChangeLogSimpleNode;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class ASTParameterObfuscated extends ChangeLogSimpleNode {
    public ASTParameterObfuscated() {
        super(32);
    }

    @Override
    public void interpret(ChangeLogNode changeLogNode, int bd, int be, int ba, AbstractChangeLog abstractChangeLog) throws DuckProtectException, IOException {
        int bb = this.jjtGetNumChildren();

        for (int i = 0; i < bb; i++) {
            ChangeLogNode changeLogNode1 = this;
            if (ba >= 0) {
                changeLogNode1 = this.jjtGetChild(i);
            }

            changeLogNode1.interpret(this, 30872, 34067, 41973, abstractChangeLog);
        }

        ASTNewMethodSignature aSTNewMethodSignature = (ASTNewMethodSignature) changeLogNode;
        aSTNewMethodSignature.setParametersObfuscated();
    }
}
