package com.eltavine.duckprotectmaster.changelog.parser.ast;

import com.eltavine.duckprotectmaster.changelog.AbstractChangeLog;
import com.eltavine.duckprotectmaster.changelog.parser.ChangeLogNode;
import com.eltavine.duckprotectmaster.changelog.parser.ChangeLogSimpleNode;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class ChangeLogASTInput extends ChangeLogSimpleNode {
    public ChangeLogASTInput() {
        super(0);
    }

    @Override
    public void interpret(ChangeLogNode changeLogNode, int bd, int ba, int be, AbstractChangeLog abstractChangeLog) throws DuckProtectException, IOException {
        int bb = this.jjtGetNumChildren();
        int bc = 0;

        while (true) {
            if (bc < bb) {
                this.jjtGetChild(bc).interpret(this, 30872, 34067, 41973, abstractChangeLog);
            } else if (ba >= 0) {
                return;
            }

            bc++;
        }
    }
}
