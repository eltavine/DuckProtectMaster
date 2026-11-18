package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;

import java.io.IOException;

public class ASTIgnoreWarningsOption extends ProGuardOptionNode {
    @Override
    public String getOptionName() {
        return "-ignorewarnings";
    }

    public ASTIgnoreWarningsOption() {
        super(61);
    }

    @Override
    public void translateOption(Object object) throws DuckProtectException, IOException {
        ((ProGuardConfigTranslator) object).addIgnoreMissingReference("*.* +");
    }
}
