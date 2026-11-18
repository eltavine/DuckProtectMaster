package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptNode;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class ASTParameterComplexAnnotationSpecifier extends DuckProtectScriptSimpleNode {
    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object1;
        DuckProtectScriptNode duckprotectScriptNode = this.jjtGetChild(0);
        duckprotectScriptNode.execute(this, scriptEnvironment1);
        ((ASTMethodParameter) object).setAnnotationSpecifier((ASTComplexAnnotationSpecifier) duckprotectScriptNode);
    }

    public ASTParameterComplexAnnotationSpecifier() {
        super(174);
    }
}
