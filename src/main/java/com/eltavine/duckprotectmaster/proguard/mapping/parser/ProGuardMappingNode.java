package com.eltavine.duckprotectmaster.proguard.mapping.parser;

import com.eltavine.duckprotectmaster.proguard.ProGuardMappingTranslator;

public interface ProGuardMappingNode {
    void translate(Object object, ProGuardMappingTranslator proGuardMappingTranslator);

    void jjtClose();

    int jjtGetNumChildren();

    void jjtAddChild(ProGuardMappingNode proGuardMappingNode, int ba);

    ProGuardMappingNode jjtGetChild(int ba);

    void jjtOpen();

    void jjtSetParent(ProGuardMappingNode proGuardMappingNode);
}
