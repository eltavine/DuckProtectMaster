package com.eltavine.duckprotectmaster.proguard.mapping.parser.ast;

import com.eltavine.duckprotectmaster.proguard.ProGuardMappingNameHolder;
import com.eltavine.duckprotectmaster.proguard.ProGuardMappingTranslator;
import com.eltavine.duckprotectmaster.proguard.mapping.parser.ProGuardMappingNode;
import com.eltavine.duckprotectmaster.proguard.mapping.parser.ProGuardMappingSimpleNode;

public class ProGuardMappingASTNewMethodName extends ProGuardMappingSimpleNode implements ProGuardMappingNameHolder {
    public String newMethodName;

    public ProGuardMappingASTNewMethodName() {
        super(9);
    }

    @Override
    public void translate(Object object, ProGuardMappingTranslator proGuardMappingTranslator) {
        ProGuardMappingNode proGuardMappingNode = (ProGuardMappingNode) object;
        super.translate(proGuardMappingNode, proGuardMappingTranslator);
        ((ProGuardMappingASTMethodNameChange) proGuardMappingNode).setNewName(this.newMethodName);
    }

    @Override
    public void acceptName(Object object) {
        this.newMethodName = (String) object;
    }
}
