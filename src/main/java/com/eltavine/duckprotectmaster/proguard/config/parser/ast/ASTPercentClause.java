package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class ASTPercentClause extends ProGuardValueNode {
    @Override
    public void translate(Object object, Object object1) throws DuckProtectException, IOException {
        ((ASTProduction3) this.jjtGetParent()).addArgumentType(this.getValue());
    }

    public ASTPercentClause() {
        super(84);
    }
}
