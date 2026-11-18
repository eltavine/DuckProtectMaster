package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;

import java.io.IOException;

public class ASTDontusemixedcaseclassnamesOption extends ProGuardOptionNode {
    private static final String OPTION_NAME = "-dontusemixedcaseclassnames";

    @Override
    public void translateOption(Object object) throws DuckProtectException, IOException {
        ((ProGuardConfigTranslator) object).setDontUseMixedCaseClassNames();
    }

    public ASTDontusemixedcaseclassnamesOption() {
        super(44);
    }

    @Override
    public String getOptionName() {
        return OPTION_NAME;
    }
}
