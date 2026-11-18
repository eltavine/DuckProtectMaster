package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.NegatableClause;
import com.eltavine.duckprotectmaster.proguard.config.parser.ProGuardConfigSimpleNode;

import java.io.IOException;

public class ASTBangClause extends ProGuardConfigSimpleNode {
    @Override
    public final void translate(Object object, Object object1) throws DuckProtectException, IOException {
        ((NegatableClause) this.jjtGetParent()).setNegated();
    }

    public ASTBangClause() {
        super(79);
    }
}
