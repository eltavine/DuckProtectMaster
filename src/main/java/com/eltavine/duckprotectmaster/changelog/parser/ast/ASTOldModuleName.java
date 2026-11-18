package com.eltavine.duckprotectmaster.changelog.parser.ast;

import com.eltavine.duckprotectmaster.script.NameValueHolder;

public class ASTOldModuleName extends ChangeLogNameNode {
    @Override
    public void passNameToParent(Object object) {
        ((NameValueHolder) object).setNameValue(super.name);
    }

    public ASTOldModuleName() {
        super(8);
    }
}
