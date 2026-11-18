package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.TypeTextHolder;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptNode;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;
import java.util.Vector;

public class ASTThrowsClause extends DuckProtectScriptSimpleNode implements TypeTextHolder {
    public Vector exceptionTypeNames = new Vector();

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        DuckProtectScriptNode duckprotectScriptNode = (DuckProtectScriptNode) object;
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object1;
        int ba = this.jjtGetNumChildren();

        for (int i = 0; i < ba; i++) {
            this.jjtGetChild(i).execute(this, scriptEnvironment1);
        }

        MethodSpecifierChildNode methodSpecifierChildNode = (MethodSpecifierChildNode) duckprotectScriptNode;
        int bc = 0;
        int bd = 0;

        for (Vector vector = this.exceptionTypeNames; bd < vector.size(); vector = this.exceptionTypeNames) {
            methodSpecifierChildNode.addThrownException((String) this.exceptionTypeNames.elementAt(bc));
            bd = ++bc;
        }
    }

    public ASTThrowsClause() {
        super(155);
    }

    @Override
    public void setTypeText(Object object) {
        this.exceptionTypeNames.addElement(object);
    }
}
