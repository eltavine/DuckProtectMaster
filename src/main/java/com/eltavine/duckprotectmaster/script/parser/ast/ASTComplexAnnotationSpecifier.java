package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.obfuscator.exclude.AnnotationMatcher;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;

import java.io.IOException;

public class ASTComplexAnnotationSpecifier extends AnnotatedSpecifierNode {
    @Override
    public boolean isLiteralName() {
        AnnotationMatcher annotationMatcher = (AnnotationMatcher) this.jjtGetChild(0);
        return annotationMatcher instanceof ASTAnnotation ? ((ASTAnnotation) annotationMatcher).isLiteralName() : false;
    }

    @Override
    public void execute(Object object1, Object object) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object;
        this.jjtGetChild(0).execute(this, scriptEnvironment1);
    }
}
