package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.ScriptStatementInfo;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class ASTContainedInClause extends DuckProtectScriptSimpleNode implements ScriptStatementInfo {
    public ASTRenameFilterParameter filterParameter;
    private static final String KEYWORD = "containedIn";

    @Override
    public int getStatementLine() {
        return ((ContainedInStatementBase) super.parent).getStatementLine();
    }

    @Override
    public String getStatementName() {
        return ((ContainedInStatementBase) super.parent).getStatementName();
    }

    @Override
    public void execute(Object object1, Object object) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object;
        if (this.jjtGetNumChildren() > 0) {
            this.filterParameter = (ASTRenameFilterParameter) this.jjtGetChild(0);
            this.filterParameter.execute(this, scriptEnvironment1);
        }
    }

    public ASTContainedInClause() {
        super(148);
    }

    public String toScriptText() {
        int flowControlKey = DuckProtectScriptSimpleNode.getFlowControlKey();
        StringBuilder stringBuilder = new StringBuilder();
        int bb = this.jjtGetNumChildren();
        int ba = flowControlKey;
        stringBuilder.append(KEYWORD);
        StringBuilder stringBuilder1 = stringBuilder;
        if (ba != 0) {
            stringBuilder.append('{');
            if (bb > 0) {
                ASTRenameFilterParameter aSTRenameFilterParameter = (ASTRenameFilterParameter) this.jjtGetChild(0);
                stringBuilder.append(aSTRenameFilterParameter.toScriptText());
            }

            stringBuilder.append('}');
            stringBuilder1 = stringBuilder;
        }

        return stringBuilder1.toString();
    }

    public ASTRenameFilterParameter getFilterParameter() {
        return this.filterParameter;
    }
}
