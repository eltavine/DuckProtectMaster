package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptNode;

import java.io.IOException;

public class ASTBasicMethodSignature extends MethodSpecifierChildNode {
    public ASTBasicMethodSignature() {
        super(205);
    }

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object1;
        DuckProtectScriptNode duckprotectScriptNode = (DuckProtectScriptNode) object;
        int ba = this.jjtGetNumChildren();

        for (int i = 0; i < ba; i++) {
            this.jjtGetChild(i).execute(this, scriptEnvironment1);
        }

        ASTMemberSpecifier aSTMemberSpecifier = (ASTMemberSpecifier) duckprotectScriptNode;
        aSTMemberSpecifier.setMethodSpecifier(super.methodSpecifier);
        aSTMemberSpecifier.setParameterAnnotations(super.parameterAnnotations);
        aSTMemberSpecifier.setMethodArgsPattern(super.argsPattern);
    }
}
