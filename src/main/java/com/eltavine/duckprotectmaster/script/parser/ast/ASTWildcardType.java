package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.TypeTextHolder;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class ASTWildcardType extends DuckProtectScriptSimpleNode {
    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        ((TypeTextHolder) object).setTypeText("*");
    }

    public ASTWildcardType() {
        super(221);
    }
}
