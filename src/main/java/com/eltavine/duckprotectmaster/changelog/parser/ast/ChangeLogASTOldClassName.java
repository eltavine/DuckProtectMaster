package com.eltavine.duckprotectmaster.changelog.parser.ast;

import com.eltavine.duckprotectmaster.changelog.ClassNameNodeSetter;

public class ChangeLogASTOldClassName extends ChangeLogNameNode {
    @Override
    public void passNameToParent(Object object) {
        ((ClassNameNodeSetter) object).acceptClassName(super.name);
    }

    public ChangeLogASTOldClassName() {
        super(11);
    }
}
