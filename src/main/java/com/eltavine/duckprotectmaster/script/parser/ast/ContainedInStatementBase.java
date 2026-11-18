package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptNode;

import java.io.IOException;
import java.util.List;

public abstract class ContainedInStatementBase extends ParameterListStatement {
    public ContainedInStatementBase(int ba) {
        super(ba);
    }

    @Override
    public void processParameters(int ba, ScriptEnvironment scriptEnvironment1) throws DuckProtectException, IOException {
        ASTContainedInClause aSTContainedInClause = null;

        for (int i = 0; i < ba; i++) {
            DuckProtectScriptNode duckprotectScriptNode = this.jjtGetChild(i);
            if (duckprotectScriptNode instanceof ASTContainedInClause) {
                aSTContainedInClause = (ASTContainedInClause) duckprotectScriptNode;
            } else {
                ASTRenameFilterParameter aSTRenameFilterParameter = (ASTRenameFilterParameter) duckprotectScriptNode;
                List list1;
                if (aSTContainedInClause != null) {
                    aSTRenameFilterParameter.setContainedInClause(aSTContainedInClause);
                    aSTContainedInClause = null;
                    list1 = super.parameters;
                } else {
                    list1 = super.parameters;
                }

                list1.add(aSTRenameFilterParameter);
            }

            duckprotectScriptNode.execute(this, scriptEnvironment1);
        }
    }
}
