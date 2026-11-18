package com.eltavine.duckprotectmaster.proguard.config.parser;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public interface ProGuardConfigNode {
    void jjtSetParent(ProGuardConfigNode proGuardConfigNode);

    void jjtClose();

    void jjtOpen();

    void translate(Object object, Object object1) throws DuckProtectException, IOException;

    ProGuardConfigNode jjtGetChild(int ba);

    ProGuardConfigNode jjtGetParent();

    void jjtAddChild(ProGuardConfigNode proGuardConfigNode, int ba);

    int jjtGetNumChildren();
}
