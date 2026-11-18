package com.eltavine.duckprotectmaster.proguard.mapping.parser.ast;

import com.eltavine.duckprotectmaster.proguard.ProGuardMappingNameHolder;
import com.eltavine.duckprotectmaster.proguard.ProGuardMappingTranslator;
import com.eltavine.duckprotectmaster.proguard.mapping.parser.ProGuardMappingNode;
import com.eltavine.duckprotectmaster.proguard.mapping.parser.ProGuardMappingSimpleNode;

public class ProGuardMappingASTOldClassName extends ProGuardMappingSimpleNode implements ProGuardMappingNameHolder {
    public String oldClassName;

    @Override
    public void acceptName(Object object) {
        this.oldClassName = (String) object;
    }

    @Override
    public void translate(Object object, ProGuardMappingTranslator proGuardMappingTranslator) {
        ProGuardMappingNode proGuardMappingNode = (ProGuardMappingNode) object;
        super.translate(proGuardMappingNode, proGuardMappingTranslator);
        ((ASTClassNameChange) proGuardMappingNode).setOldName(this.oldClassName);
    }

    public ProGuardMappingASTOldClassName() {
        super(5);
    }
}
