package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptNode;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class ASTMemberComplexAnnotationSpecifier extends DuckProtectScriptSimpleNode {
    @Override
    public void execute(Object object1, Object object) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object;
        DuckProtectScriptNode duckprotectScriptNode = this.jjtGetChild(0);
        duckprotectScriptNode.execute(this, scriptEnvironment1);
        if (super.parent instanceof ASTRenameFilterParameter) {
            ((ASTRenameFilterParameter) super.parent).setMemberAnnotation((ASTComplexAnnotationSpecifier) duckprotectScriptNode);
        }
    }

    public ASTMemberComplexAnnotationSpecifier() {
        super(172);
    }
}
