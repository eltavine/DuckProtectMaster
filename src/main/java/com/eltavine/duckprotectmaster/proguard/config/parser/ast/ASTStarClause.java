package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardNameReceiver;

import java.io.IOException;

public class ASTStarClause extends ProGuardValueNode {
    public ASTStarClause() {
        super(90);
    }

    @Override
    public void translate(Object object, Object object1) throws DuckProtectException, IOException {
        ((ProGuardNameReceiver) this.jjtGetParent()).setName(this.getValue());
    }
}
