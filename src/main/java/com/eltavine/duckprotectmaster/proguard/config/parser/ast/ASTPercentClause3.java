package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;

import java.io.IOException;

public class ASTPercentClause3 extends ProGuardValueNode {
    @Override
    public void translate(Object object1, Object object) throws DuckProtectException, IOException {
        ProGuardConfigTranslator proGuardConfigTranslator = (ProGuardConfigTranslator) object;
        ((ASTLparenClause) this.jjtGetParent()).setReturnType(this.getValue());
        if (!this.getValue().equals("***")) {
            proGuardConfigTranslator.logWarning("Method return types other than '***' are not supported in a method specification : '" + this.getValue() + "'");
        }
    }

    public ASTPercentClause3() {
        super(87);
    }
}
