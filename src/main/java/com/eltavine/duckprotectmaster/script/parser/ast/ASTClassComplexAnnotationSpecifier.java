package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptNode;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class ASTClassComplexAnnotationSpecifier extends DuckProtectScriptSimpleNode {
    public ASTClassComplexAnnotationSpecifier() {
        super(171);
    }

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object1;
        DuckProtectScriptNode duckprotectScriptNode = (DuckProtectScriptNode) object;
        DuckProtectScriptNode duckprotectScriptNode1 = this.jjtGetChild(0);
        duckprotectScriptNode1.execute(this, scriptEnvironment1);
        if (super.parent instanceof ASTRenameFilterParameter) {
            ((ASTRenameFilterParameter) duckprotectScriptNode).setClassAnnotation((ASTComplexAnnotationSpecifier) duckprotectScriptNode1);
        }
    }
}
