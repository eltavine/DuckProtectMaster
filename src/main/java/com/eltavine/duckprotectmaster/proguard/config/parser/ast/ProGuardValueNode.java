package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;
import com.eltavine.duckprotectmaster.proguard.config.parser.ProGuardConfigNode;
import com.eltavine.duckprotectmaster.proguard.config.parser.ProGuardConfigSimpleNode;

import java.io.IOException;

public abstract class ProGuardValueNode extends ProGuardConfigSimpleNode {
    public String value;

    public final String getValue() {
        return this.value;
    }

    public ProGuardValueNode(int ba) {
        super(ba);
    }

    @Override
    public void translate(Object object, Object object1) throws DuckProtectException, IOException {
        ProGuardConfigNode proGuardConfigNode = (ProGuardConfigNode) object;
        ProGuardConfigTranslator proGuardConfigTranslator = (ProGuardConfigTranslator) object1;
        super.translate(proGuardConfigNode, proGuardConfigTranslator);
    }

    public final void setValue(String string) {
        this.value = string.trim();
    }
}
