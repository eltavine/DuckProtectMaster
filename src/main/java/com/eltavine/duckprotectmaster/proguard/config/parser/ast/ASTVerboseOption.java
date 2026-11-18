package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;

import java.io.IOException;

public class ASTVerboseOption extends ProGuardOptionNode {
    private static final String OPTION_NAME = "-verbose";

    @Override
    public void translateOption(Object object) throws DuckProtectException, IOException {
        ((ProGuardConfigTranslator) object).setVerbose();
    }

    public ASTVerboseOption() {
        super(58);
    }

    @Override
    public String getOptionName() {
        return OPTION_NAME;
    }
}
