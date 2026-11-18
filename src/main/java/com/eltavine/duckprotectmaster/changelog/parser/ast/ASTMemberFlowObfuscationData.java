package com.eltavine.duckprotectmaster.changelog.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;
import java.util.List;

public class ASTMemberFlowObfuscationData extends FlowObfuscationDataNode {
    @Override
    public void applyToChangeLog(Object object) throws DuckProtectException, IOException {
        if (super.className != null) {
            List list1 = super.values;
            String string = super.className;
            super.changeLog.addMemberFlowObfuscationData(string, list1);
        }
    }

    public ASTMemberFlowObfuscationData() {
        super(43);
    }
}
