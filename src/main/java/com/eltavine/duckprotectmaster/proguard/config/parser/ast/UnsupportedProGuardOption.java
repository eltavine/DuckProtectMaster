package com.eltavine.duckprotectmaster.proguard.config.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.proguard.ProGuardConfigTranslator;

import java.io.IOException;

public abstract class UnsupportedProGuardOption extends ProGuardConfigOptionBase {
    @Override
    public final void translateOption(Object object) throws DuckProtectException, IOException {
    }

    @Override
    public final void translate(Object object1, Object object) throws DuckProtectException, IOException {
        ((ProGuardConfigTranslator) object).logWarning("ProGuard '" + this.getOptionName() + "' command is not supported.");
    }

    public UnsupportedProGuardOption(int ba) {
        super(ba);
    }
}
