package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class ASTIgnoreMissingReferencesStatement extends ParameterListStatement {
    @Override
    public String getStatementName() {
        return "ignoreMissingReferences";
    }

    public ASTIgnoreMissingReferencesStatement() {
        super(28);
    }

    @Override
    public void executeStatement(Object object, Object object1, Object object2, Object object3) throws DuckProtectException, IOException {
        int ba = (Integer) object1;
        int bb = (Integer) object3;
        int bc = (Integer) object2;
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object;
        scriptEnvironment1.addIgnoreMissingReferencesStatement(this);
        this.printMessageSummary(scriptEnvironment1, ba, bc, bb, "while executing");
    }

    @Override
    public void printStartMessage(Object object) {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object;
        String string = DuckProtectScriptSimpleNode.getTimestampPrefix() + " Setting references to be ignored...";
        scriptEnvironment1.getLogWriter().println(string);
        System.out.println(string);
    }
}
