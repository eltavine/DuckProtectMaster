package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;
import com.eltavine.duckprotectmaster.proguard.ProGuardNameReceiver;
import com.eltavine.duckprotectmaster.proguard.config.parser.ProGuardConfigSimpleNode;

import java.io.IOException;

public class ASTProduction1 extends ProGuardConfigSimpleNode implements ProGuardNameReceiver {
    public String fieldType;
    public String fieldName;

    public void setFieldType(String string) {
        this.fieldType = string;
    }

    @Override
    public final void translate(Object object1, Object object) throws DuckProtectException, IOException {
        ProGuardConfigTranslator proGuardConfigTranslator = (ProGuardConfigTranslator) object;

        for (int i = 0; i < this.jjtGetNumChildren(); i++) {
            this.jjtGetChild(i).translate(this, proGuardConfigTranslator);
        }

        ASTProduction6 aSTProduction6 = (ASTProduction6) this.jjtGetParent();
        aSTProduction6.markAsField();
        aSTProduction6.setName(this.fieldName);
        aSTProduction6.setMemberType(this.fieldType);
    }

    @Override
    public void setName(String string) {
        this.fieldName = string;
    }

    public ASTProduction1() {
        super(77);
    }
}
