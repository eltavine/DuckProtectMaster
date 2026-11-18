package com.eltavine.duckprotectmaster.script.parser;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.parser.ast.SummarizingStatementNode;

import java.io.IOException;

public interface DuckProtectScriptNode {
    int jjtGetNumChildren();

    void jjtOpen();

    void jjtClose();

    DuckProtectScriptNode jjtGetChild(int ba);

    void jjtAddChild(DuckProtectScriptNode duckprotectScriptNode, int ba);

    DuckProtectScriptNode jjtGetParent();

    SummarizingStatementNode getSummarizingStatement();

    void jjtSetParent(DuckProtectScriptNode duckprotectScriptNode);

    void execute(Object object, Object object1) throws DuckProtectException, IOException;
}
