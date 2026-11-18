package com.eltavine.duckprotectmaster.changelog.parser.ast;

import com.eltavine.duckprotectmaster.changelog.AbstractChangeLog;
import com.eltavine.duckprotectmaster.changelog.parser.ChangeLogNode;
import com.eltavine.duckprotectmaster.changelog.parser.ChangeLogSimpleNode;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public abstract class ChangeLogValueListNode extends ChangeLogSimpleNode {
    @Override
    public final void interpret(ChangeLogNode changeLogNode, int bc, int bd, int be, AbstractChangeLog abstractChangeLog) throws DuckProtectException, IOException {
        FlowObfuscationDataNode flowObfuscationDataNode = (FlowObfuscationDataNode) changeLogNode;
        int ba = this.jjtGetNumChildren();

        for (int i = 0; i < ba; i++) {
            String string = ((ChangeLogValueNode) this.jjtGetChild(i)).getValue();
            flowObfuscationDataNode.addValue(string);
        }
    }

    public ChangeLogValueListNode(int ba) {
        super(ba);
    }
}
