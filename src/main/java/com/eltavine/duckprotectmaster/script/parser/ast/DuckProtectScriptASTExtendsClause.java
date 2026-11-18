package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.TypeTextHolder;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptNode;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class DuckProtectScriptASTExtendsClause extends DuckProtectScriptSimpleNode implements TypeTextHolder {
    public String superclassName;

    public DuckProtectScriptASTExtendsClause() {
        super(153);
    }

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object1;
        DuckProtectScriptNode duckprotectScriptNode = (DuckProtectScriptNode) object;
        int ba = this.jjtGetNumChildren();

        for (int i = 0; i < ba; i++) {
            this.jjtGetChild(i).execute(this, scriptEnvironment1);
        }

        ASTRenameFilterParameter aSTRenameFilterParameter = (ASTRenameFilterParameter) duckprotectScriptNode;
        if (this.superclassName != null) {
            aSTRenameFilterParameter.setExtendsClassName(this.superclassName);
        }

        if (ba > 1) {
            for (int i = 0; i < ba; i++) {
                DuckProtectScriptNode duckprotectScriptNode1 = this.jjtGetChild(i);
                if (duckprotectScriptNode1 instanceof ASTComplexAnnotationSpecifier) {
                    aSTRenameFilterParameter.setExtendsAnnotation((ASTComplexAnnotationSpecifier) duckprotectScriptNode1);
                }
            }
        }
    }

    @Override
    public void setTypeText(Object object) {
        this.superclassName = (String) object;
    }
}
