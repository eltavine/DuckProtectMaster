package com.eltavine.duckprotectmaster.changelog.parser.ast;

import com.eltavine.duckprotectmaster.changelog.AbstractChangeLog;
import com.eltavine.duckprotectmaster.changelog.ChangeLogNameHolder;
import com.eltavine.duckprotectmaster.changelog.parser.ChangeLogNode;
import com.eltavine.duckprotectmaster.changelog.parser.ChangeLogSimpleNode;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class ChangeLogASTNewFieldName extends ChangeLogSimpleNode implements ChangeLogNameHolder {
    public String newFieldName;

    public ChangeLogASTNewFieldName() {
        super(16);
    }

    @Override
    public void setParsedName(Object object) {
        this.newFieldName = (String) object;
    }

    @Override
    public void interpret(ChangeLogNode changeLogNode, int ba, int bb, int bc, AbstractChangeLog abstractChangeLog) throws DuckProtectException, IOException {
        long bh = (long) ba << 32 | (long) bb << 48 >>> 32 | (long) bc << 48 >>> 48;
        long bd = ((long) ba << 32 | (long) bb << 48 >>> 32 | (long) bc << 48 >>> 48) ^ 23274683321374L;
        long bi = ((long) ba << 32 | (long) bb << 48 >>> 32 | (long) bc << 48 >>> 48) ^ 0L;
        int be = (int) ((bh ^ 0L) >>> 32);
        int bf = (int) (bi << 32 >>> 48);
        int bg = (int) (bi << 48 >>> 48);
        this.jjtGetChild(0).interpret(this, be, bf, bg, abstractChangeLog);
        ChangeLogASTFieldNameChange changeLogASTFieldNameChange = (ChangeLogASTFieldNameChange) changeLogNode;
        String string = this.newFieldName;
        changeLogASTFieldNameChange.setNewFieldName(string);
    }
}
