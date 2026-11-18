package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.obfuscator.exclude.QualifiedNameMatcher;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.TypeTextHolder;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptNode;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class ASTQualifiedClassName extends DuckProtectScriptSimpleNode {
    public StringBuilder nameBuilder = new StringBuilder();

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        DuckProtectScriptNode duckprotectScriptNode = (DuckProtectScriptNode) object;
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object1;
        int ba = this.jjtGetNumChildren();

        for (int i = 0; i < ba; i++) {
            DuckProtectScriptNode duckprotectScriptNode1 = this.jjtGetChild(i);
            duckprotectScriptNode1.execute(this, scriptEnvironment1);
            QualifiedNameMatcher qualifiedNameMatcher = (QualifiedNameMatcher) duckprotectScriptNode1;
            this.nameBuilder.append(qualifiedNameMatcher.getSpecText());
        }

        TypeTextHolder typeTextHolder = (TypeTextHolder) duckprotectScriptNode;
        typeTextHolder.setTypeText(this.getInternalName());
    }

    public String getInternalName() {
        return this.nameBuilder.toString().replace('.', '/');
    }

    public ASTQualifiedClassName() {
        super(217);
    }
}
