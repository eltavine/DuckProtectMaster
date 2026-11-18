package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.config.ObfuscateOptions;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class ScriptHelperObfuscateCallback extends CallbackAdapter {
    public final ScriptHelperWizard wizard;

    @Override
    public void onDialogResult_v(Object object, Object object1) throws DuckProtectException, IOException {
        this.onObfuscateOptionsResult((ObfuscateOptions) object, (Integer) object1);
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.wizard.finishWizard();
    }

    public ScriptHelperObfuscateCallback(ScriptHelperWizard scriptHelperWizard) {
        this.wizard = scriptHelperWizard;
    }

    public void onObfuscateOptionsResult(ObfuscateOptions obfuscateOptions1, Integer integer) throws DuckProtectException, IOException {
        ScriptHelperWizard.accessOnObfuscateOptionsResult(this.wizard, obfuscateOptions1, integer);
    }
}
