package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardClassNameClause;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;
import com.eltavine.duckprotectmaster.proguard.ProGuardNameReceiver;
import com.eltavine.duckprotectmaster.proguard.config.parser.ProGuardConfigSimpleNode;

import java.io.IOException;

public class ASTAtClause extends ProGuardConfigSimpleNode implements ProGuardNameReceiver {
    public String annotationName;

    @Override
    public final void translate(Object object1, Object object) throws DuckProtectException, IOException {
        ProGuardConfigTranslator proGuardConfigTranslator = (ProGuardConfigTranslator) object;
        ((ASTStarClause2) this.jjtGetChild(0)).translate(this, proGuardConfigTranslator);
        ((ProGuardClassNameClause) this.jjtGetParent()).setAnnotationName(this.annotationName);
    }

    public ASTAtClause() {
        super(80);
    }

    @Override
    public void setName(String string) {
        this.annotationName = string;
    }
}
