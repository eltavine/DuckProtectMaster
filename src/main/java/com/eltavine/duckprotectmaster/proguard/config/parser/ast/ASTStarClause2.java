package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.NegatableClause;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;
import com.eltavine.duckprotectmaster.proguard.ProGuardNameReceiver;
import com.eltavine.duckprotectmaster.proguard.config.parser.ProGuardConfigNode;

import java.io.IOException;

public class ASTStarClause2 extends ProGuardValueNode implements NegatableClause {
    public boolean negated;

    public boolean isNegated() {
        return this.negated;
    }

    public ASTStarClause2() {
        super(89);
    }

    @Override
    public void setNegated() {
        this.negated = true;
    }

    @Override
    public void translate(Object object1, Object object) throws DuckProtectException, IOException {
        ProGuardConfigTranslator proGuardConfigTranslator = (ProGuardConfigTranslator) object;

        for (int i = 0; i < this.jjtGetNumChildren(); i++) {
            this.jjtGetChild(i).translate(this, proGuardConfigTranslator);
        }

        ProGuardConfigNode proGuardConfigNode = this.jjtGetParent();
        if (proGuardConfigNode instanceof ProGuardNameReceiver) {
            ((ProGuardNameReceiver) proGuardConfigNode).setName(this.getValue());
        }
    }
}
