package com.eltavine.duckprotectmaster.changelog.parser.ast;

import com.eltavine.duckprotectmaster.changelog.AbstractChangeLog;
import com.eltavine.duckprotectmaster.changelog.parser.ChangeLogNode;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class ChangeLogASTMethodSignature extends ChangeLogMethodSignatureNode {
    @Override
    public void interpret(ChangeLogNode changeLogNode, int ba, int bd, int be, AbstractChangeLog abstractChangeLog) throws DuckProtectException, IOException {
        int bb = this.jjtGetNumChildren();
        int bc = 0;

        while (bc < bb) {
            this.jjtGetChild(bc).interpret(this, 30872, 34067, 41973, abstractChangeLog);
            if (ba >= 0) {
                bc++;
            }
        }

        ((ChangeLogASTMethodNameChange) changeLogNode).setOldSignature(super.methodName, super.argumentTypes);
    }

    public ChangeLogASTMethodSignature() {
        super(26);
    }
}
