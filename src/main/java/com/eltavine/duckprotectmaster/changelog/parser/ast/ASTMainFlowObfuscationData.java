package com.eltavine.duckprotectmaster.changelog.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class ASTMainFlowObfuscationData extends FlowObfuscationDataNode {
    @Override
    public void applyToChangeLog(Object object) throws DuckProtectException, IOException {
        if (super.className != null) {
            super.changeLog.addMainFlowObfuscationData(super.className, super.values);
        }
    }

    public ASTMainFlowObfuscationData() {
        super(41);
    }
}
