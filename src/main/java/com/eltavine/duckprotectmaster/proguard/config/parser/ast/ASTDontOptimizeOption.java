package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;

import java.io.IOException;

public class ASTDontOptimizeOption extends ProGuardOptionNode {
    private static final String OPTION_NAME = "-dontoptimize";

    public ASTDontOptimizeOption() {
        super(25);
    }

    @Override
    public String getOptionName() {
        return OPTION_NAME;
    }

    @Override
    public void translateOption(Object object) throws DuckProtectException, IOException {
        ((ProGuardConfigTranslator) object).setDontOptimize();
    }
}
