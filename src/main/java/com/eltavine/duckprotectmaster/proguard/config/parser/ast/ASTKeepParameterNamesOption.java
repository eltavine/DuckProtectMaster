package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;

import java.io.IOException;

public class ASTKeepParameterNamesOption extends ProGuardOptionNode {
    private static final String OPTION_NAME = "-keepparameternames";

    @Override
    public void translateOption(Object object) throws DuckProtectException, IOException {
        ((ProGuardConfigTranslator) object).setKeepParameterNames();
    }

    @Override
    public String getOptionName() {
        return OPTION_NAME;
    }

    public ASTKeepParameterNamesOption() {
        super(49);
    }
}
