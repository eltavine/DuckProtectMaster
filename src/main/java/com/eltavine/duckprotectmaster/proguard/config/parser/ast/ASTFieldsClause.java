package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardNameReceiver;
import com.eltavine.duckprotectmaster.proguard.config.parser.ProGuardConfigSimpleNode;

import java.io.IOException;

public class ASTFieldsClause extends ProGuardConfigSimpleNode {
    public ASTFieldsClause() {
        super(91);
    }

    @Override
    public void translate(Object object, Object object1) throws DuckProtectException, IOException {
        ((ProGuardNameReceiver) this.jjtGetParent()).setName("*");
    }
}
