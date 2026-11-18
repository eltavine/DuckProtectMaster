package com.eltavine.duckprotectmaster.proguard.mapping.parser.ast;

import com.eltavine.duckprotectmaster.proguard.ProGuardMappingTranslator;
import com.eltavine.duckprotectmaster.proguard.mapping.parser.ProGuardMappingNode;
import com.eltavine.duckprotectmaster.proguard.mapping.parser.ProGuardMappingSimpleNode;

public class ProGuardMappingASTArrayLevel extends ProGuardMappingSimpleNode {
    public ProGuardMappingASTArrayLevel() {
        super(17);
    }

    @Override
    public void translate(Object object, ProGuardMappingTranslator proGuardMappingTranslator) {
        ProGuardMappingNode proGuardMappingNode = (ProGuardMappingNode) object;
        super.translate(proGuardMappingNode, proGuardMappingTranslator);
        ((ProGuardMappingASTQualifiedType) proGuardMappingNode).incrementArrayDimensions();
    }
}
