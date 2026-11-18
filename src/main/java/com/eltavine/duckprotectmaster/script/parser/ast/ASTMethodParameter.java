package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.obfuscator.exclude.AnnotationSpecifierHolder;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.TypeTextHolder;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptNode;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class ASTMethodParameter extends DuckProtectScriptSimpleNode implements TypeTextHolder, AnnotationSpecifierHolder {
    public ASTComplexAnnotationSpecifier annotationSpecifier;
    public String typeName;

    public ASTMethodParameter() {
        super(214);
    }

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        DuckProtectScriptNode duckprotectScriptNode = (DuckProtectScriptNode) object;
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object1;
        int ba = this.jjtGetNumChildren();

        for (int i = 0; i < ba; i++) {
            this.jjtGetChild(i).execute(this, scriptEnvironment1);
        }

        DuckProtectScriptASTMethodArguments duckprotectScriptASTMethodArguments = (DuckProtectScriptASTMethodArguments) duckprotectScriptNode;
        duckprotectScriptASTMethodArguments.setTypeText(this.typeName);
        duckprotectScriptASTMethodArguments.addArgumentAnnotation(this.annotationSpecifier);
    }

    @Override
    public void setAnnotationSpecifier(ASTComplexAnnotationSpecifier aSTComplexAnnotationSpecifier) {
        this.annotationSpecifier = aSTComplexAnnotationSpecifier;
    }

    @Override
    public void setTypeText(Object object) {
        this.typeName = (String) object;
    }
}
