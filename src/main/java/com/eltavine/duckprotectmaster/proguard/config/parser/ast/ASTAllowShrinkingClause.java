package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;
import com.eltavine.duckprotectmaster.proguard.config.parser.ProGuardConfigNode;

import java.io.IOException;

public class ASTAllowShrinkingClause extends ProGuardValueNode {
    public ASTAllowShrinkingClause() {
        super(15);
    }

    @Override
    public void translate(Object object, Object object1) throws DuckProtectException, IOException {
        ProGuardConfigNode proGuardConfigNode = (ProGuardConfigNode) object;
        ProGuardConfigTranslator proGuardConfigTranslator = (ProGuardConfigTranslator) object1;
        super.translate(proGuardConfigNode, proGuardConfigTranslator);
        ((ProGuardKeepOptionBase) this.jjtGetParent()).addItem(this.getValue());
    }
}
