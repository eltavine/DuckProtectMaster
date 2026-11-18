package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;

import java.io.IOException;

public class ASTSingleRenameFilterParameter extends ParameterListStatement {
    private static final String STATEMENT_NAME = "Single exclude parameter";

    @Override
    public void executeStatement(Object object, Object object1, Object object2, Object object3) throws DuckProtectException, IOException {
    }

    @Override
    public String getStatementName() {
        return STATEMENT_NAME;
    }

    public ASTRenameFilterParameter getRenameFilterParameter() {
        return (ASTRenameFilterParameter) this.jjtGetChild(0);
    }

    @Override
    public void printStartMessage(Object object) {
    }

    @Override
    public void execute(Object object1, Object object) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object;
        this.jjtGetChild(0).execute(this, scriptEnvironment1);
    }

    public ASTSingleRenameFilterParameter() {
        super(52);
    }
}
