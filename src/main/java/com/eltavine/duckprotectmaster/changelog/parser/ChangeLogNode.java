package com.eltavine.duckprotectmaster.changelog.parser;

import com.eltavine.duckprotectmaster.changelog.AbstractChangeLog;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public interface ChangeLogNode {
    void interpret(ChangeLogNode changeLogNode, int ba, int bb, int bc, AbstractChangeLog abstractChangeLog) throws DuckProtectException, IOException;

    ChangeLogNode jjtGetChild(int ba);

    void jjtOpen();

    void dump();

    void jjtSetParent(ChangeLogNode changeLogNode);

    void jjtClose();

    int jjtGetNumChildren();

    void jjtAddChild(ChangeLogNode changeLogNode, int ba);
}
