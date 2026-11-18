package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;

import java.io.IOException;

public class ASTBaseDirectoryOption extends ProGuardOptionNode {
    private static final String OPTION_NAME = "-basedirectory";

    @Override
    public String getOptionName() {
        return OPTION_NAME;
    }

    public ASTBaseDirectoryOption() {
        super(6);
    }

    @Override
    public void translateOption(Object object) throws DuckProtectException, IOException {
        ((ProGuardConfigTranslator) object).setBaseDirectory(((ASTQuote122Clause) this.jjtGetChild(0)).getValue());
    }
}
