package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;

import java.io.IOException;

public class ASTDontShrinkOption extends ProGuardOptionNode {
    private static final String OPTION_NAME = "-dontshrink";

    @Override
    public void translateOption(Object object) throws DuckProtectException, IOException {
        ((ProGuardConfigTranslator) object).setDontShrink();
    }

    public ASTDontShrinkOption() {
        super(22);
    }

    @Override
    public String getOptionName() {
        return OPTION_NAME;
    }
}
