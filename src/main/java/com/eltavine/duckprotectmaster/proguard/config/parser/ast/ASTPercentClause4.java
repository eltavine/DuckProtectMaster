package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;

import java.io.IOException;

public class ASTPercentClause4 extends ProGuardValueNode {
    @Override
    public final void translate(Object object1, Object object) throws DuckProtectException, IOException {
        ((ProGuardConfigTranslator) object).logWarning("Invalid syntax. Field type '" + this.getValue() + "' appears with '<fields>'. Field type ignored.");
    }

    public ASTPercentClause4() {
        super(86);
    }
}
