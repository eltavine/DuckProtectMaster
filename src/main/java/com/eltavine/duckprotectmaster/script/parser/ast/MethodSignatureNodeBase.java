package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.obfuscator.exclude.MethodArgsPattern;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

public abstract class MethodSignatureNodeBase extends DuckProtectScriptSimpleNode {
    public MethodArgsPattern argsPattern;
    public ASTComplexAnnotationSpecifier[] parameterAnnotations;

    public MethodSignatureNodeBase(int ba) {
        super(ba);
    }

    public final void setParameterAnnotations(ASTComplexAnnotationSpecifier[] aSTComplexAnnotationSpecifiers) {
        this.parameterAnnotations = aSTComplexAnnotationSpecifiers;
    }

    public final void setArgsPattern(MethodArgsPattern methodArgsPattern1) {
        this.argsPattern = methodArgsPattern1;
    }
}
