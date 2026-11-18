package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class ASTPercentClause2 extends ProGuardValueNode {
    public ASTPercentClause2() {
        super(85);
    }

    @Override
    public void translate(Object object, Object object1) throws DuckProtectException, IOException {
        ((ASTProduction1) this.jjtGetParent()).setFieldType(this.getValue());
    }
}
