package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;

import java.io.IOException;

public class ASTOverloadAggressivelyOption extends ProGuardOptionNode {
    private static final String OPTION_NAME = "-overloadaggressively";

    @Override
    public String getOptionName() {
        return OPTION_NAME;
    }

    public ASTOverloadAggressivelyOption() {
        super(42);
    }

    @Override
    public void translateOption(Object object) throws DuckProtectException, IOException {
        ((ProGuardConfigTranslator) object).setOverloadAggressively();
    }
}
