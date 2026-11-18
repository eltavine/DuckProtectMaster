package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;

import java.io.IOException;

public class ASTDontPreverifyOption extends ProGuardOptionNode {
    private static final String OPTION_NAME = "-dontpreverify";

    @Override
    public String getOptionName() {
        return OPTION_NAME;
    }

    @Override
    public void translateOption(Object object) throws DuckProtectException, IOException {
        ((ProGuardConfigTranslator) object).setDontPreverify();
    }

    public ASTDontPreverifyOption() {
        super(55);
    }
}
