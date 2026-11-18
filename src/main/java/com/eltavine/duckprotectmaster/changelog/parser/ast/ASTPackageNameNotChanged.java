package com.eltavine.duckprotectmaster.changelog.parser.ast;

import com.eltavine.duckprotectmaster.changelog.AbstractChangeLog;
import com.eltavine.duckprotectmaster.changelog.parser.ChangeLogNode;
import com.eltavine.duckprotectmaster.changelog.parser.ChangeLogSimpleNode;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class ASTPackageNameNotChanged extends ChangeLogSimpleNode {
    public ASTPackageNameNotChanged() {
        super(6);
    }

    @Override
    public void interpret(ChangeLogNode changeLogNode, int ba, int bb, int bc, AbstractChangeLog abstractChangeLog) throws DuckProtectException, IOException {
        ((ASTPackageChange) changeLogNode).setPackageNameNotChanged();
    }
}
