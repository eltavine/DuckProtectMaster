package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.ScriptStatementInfo;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptNode;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

public class ASTGrouping extends DuckProtectScriptSimpleNode implements ScriptStatementInfo {
    public Vector filterParameters = new Vector();

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object1;
        DuckProtectScriptNode duckprotectScriptNode = (DuckProtectScriptNode) object;
        int ba = this.jjtGetNumChildren();

        for (int i = 0; i < ba; i++) {
            ASTRenameFilterParameter aSTRenameFilterParameter = (ASTRenameFilterParameter) this.jjtGetChild(i);
            aSTRenameFilterParameter.execute(this, scriptEnvironment1);
            this.filterParameters.add(aSTRenameFilterParameter);
        }
    }

    public ASTGrouping() {
        super(42);
    }

    @Override
    public int getStatementLine() {
        return ((ASTGroupingsStatement) super.parent).getStatementLine();
    }

    @Override
    public String getStatementName() {
        return ((ASTGroupingsStatement) super.parent).getStatementName();
    }

    public Enumeration getFilterParameters() {
        return this.filterParameters.elements();
    }
}
