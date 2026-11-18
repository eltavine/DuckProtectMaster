package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class ASTPlusSignatureClasses extends DuckProtectScriptSimpleNode {
    public ASTPlusSignatureClasses() {
        super(156);
    }

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        ((DuckProtectScriptASTMethodSignature) object).setPlusSignatureClasses();
    }
}
