package com.eltavine.duckprotectmaster.changelog.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.NameValueHolder;

import java.io.IOException;

public class ASTModuleChange extends ChangeLogEntryNode implements NameValueHolder {
    public String moduleName;

    @Override
    public void applyToChangeLog(Object object) throws DuckProtectException, IOException {
    }

    @Override
    public void setNameValue(String string) {
        this.moduleName = string;
    }

    @Override
    public void beginEntry(Object object, Object object1) {
    }

    public ASTModuleChange() {
        super(4);
    }
}
