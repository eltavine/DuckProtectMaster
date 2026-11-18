package com.eltavine.duckprotectmaster.changelog.parser.ast;

import com.eltavine.duckprotectmaster.changelog.AbstractChangeLog;
import com.eltavine.duckprotectmaster.changelog.parser.ChangeLogNode;
import com.eltavine.duckprotectmaster.changelog.parser.ChangeLogSimpleNode;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class ASTNewLineNumber extends ChangeLogSimpleNode {
    @Override
    public void interpret(ChangeLogNode changeLogNode, int ba, int bb, int bc, AbstractChangeLog abstractChangeLog) throws DuckProtectException, IOException {
        int bd = (int) ((((long) ba << 32 | (long) bb << 48 >>> 32 | (long) bc << 48 >>> 48) ^ 29099041019815L) >>> 48);
        long be = (((long) ba << 32 | (long) bb << 48 >>> 32 | (long) bc << 48 >>> 48) ^ 29099041019815L) << 16 >>> 16;
        ASTLineNumberChange aSTLineNumberChange = (ASTLineNumberChange) changeLogNode;
        String string1 = ((ChangeLogValueNode) this.jjtGetChild(0)).getValue();
        short bf = (short) bd;
        String string = string1;
        aSTLineNumberChange.addOldLineNumber(string);
    }

    public ASTNewLineNumber() {
        super(37);
    }
}
