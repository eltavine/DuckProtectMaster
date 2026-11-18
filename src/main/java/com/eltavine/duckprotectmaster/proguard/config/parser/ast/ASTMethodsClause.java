package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.config.parser.ProGuardConfigSimpleNode;

import java.io.IOException;
import java.util.ArrayList;

public class ASTMethodsClause extends ProGuardConfigSimpleNode {
    public ASTMethodsClause() {
        super(92);
    }

    @Override
    public void translate(Object object, Object object1) throws DuckProtectException, IOException {
        ASTLparenClause aSTLparenClause = (ASTLparenClause) this.jjtGetParent();
        aSTLparenClause.setName("*");
        ArrayList arrayList = new ArrayList(1);
        arrayList.add("*");
        aSTLparenClause.setArgumentTypes(arrayList);
    }
}
