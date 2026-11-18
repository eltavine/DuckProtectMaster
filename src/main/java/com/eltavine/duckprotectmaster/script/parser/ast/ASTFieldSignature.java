package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.obfuscator.exclude.MemberSpecifierHandler;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.TypeTextHolder;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class ASTFieldSignature extends DuckProtectScriptSimpleNode implements TypeTextHolder {
    public String fieldType;
    public ASTComplexFieldSpecifier fieldSpecifier;

    public ASTFieldSignature() {
        super(200);
    }

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object1;
        MemberSpecifierHandler memberSpecifierHandler = (MemberSpecifierHandler) object;
        int ba = this.jjtGetNumChildren();

        for (int i = 0; i < ba; i++) {
            this.jjtGetChild(i).execute(this, scriptEnvironment1);
        }

        if (this.fieldSpecifier != null) {
            memberSpecifierHandler.setFieldSpecifier(this.fieldSpecifier);
        }

        if (this.fieldType != null) {
            memberSpecifierHandler.setFieldType(this.fieldType);
        }
    }

    public void setFieldSpecifier(ASTComplexFieldSpecifier aSTComplexFieldSpecifier) {
        this.fieldSpecifier = aSTComplexFieldSpecifier;
    }

    @Override
    public void setTypeText(Object object) {
        this.fieldType = (String) object;
    }
}
