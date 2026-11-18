package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;

import java.io.IOException;

public class ASTNTStatement extends ScriptStatementNode {
    public SummarizingStatementNode statement;

    @Override
    public void execute(Object object1, Object object) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object;
        this.statement = (SummarizingStatementNode) this.jjtGetChild(0);
        this.statement.execute(this, scriptEnvironment1);
    }

    public ASTNTStatement() {
        super(1);
    }
}
