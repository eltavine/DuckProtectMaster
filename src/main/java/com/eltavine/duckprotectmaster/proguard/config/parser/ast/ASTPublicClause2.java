package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.NegatableClause;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;
import com.eltavine.duckprotectmaster.proguard.ProGuardModifierReceiver;
import com.eltavine.duckprotectmaster.proguard.config.parser.ProGuardConfigNode;

import java.io.IOException;

public class ASTPublicClause2 extends ProGuardValueNode implements NegatableClause {
    public boolean negated;

    @Override
    public void translate(Object object, Object object1) throws DuckProtectException, IOException {
        ProGuardConfigNode proGuardConfigNode = (ProGuardConfigNode) object;
        ProGuardConfigTranslator proGuardConfigTranslator = (ProGuardConfigTranslator) object1;
        super.translate(proGuardConfigNode, proGuardConfigTranslator);
        ((ProGuardModifierReceiver) this.jjtGetParent()).addModifier((this.negated ? "!" : "") + this.getValue());
    }

    @Override
    public void setNegated() {
        this.negated = true;
    }

    public ASTPublicClause2() {
        super(95);
    }
}
