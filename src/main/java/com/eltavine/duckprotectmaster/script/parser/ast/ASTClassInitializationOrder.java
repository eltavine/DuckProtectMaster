package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.TypeTextHolder;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptNode;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class ASTClassInitializationOrder extends DuckProtectScriptSimpleNode implements TypeTextHolder {
    public String precedingClassName;
    public String followingClassName;

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object1;
        DuckProtectScriptNode duckprotectScriptNode = (DuckProtectScriptNode) object;
        int ba = this.jjtGetNumChildren();

        for (int i = 0; i < ba; i++) {
            this.jjtGetChild(i).execute(this, scriptEnvironment1);
        }

        ASTClassInitializationOrderStatement aSTClassInitializationOrderStatement = (ASTClassInitializationOrderStatement) duckprotectScriptNode;
        aSTClassInitializationOrderStatement.addInitializationOrder(this.precedingClassName, this.followingClassName);
    }

    public ASTClassInitializationOrder() {
        super(84);
    }

    @Override
    public void setTypeText(Object object) {
        String string = (String) object;
        if (this.precedingClassName == null) {
            this.precedingClassName = string;
        } else {
            this.followingClassName = string;
        }
    }
}
