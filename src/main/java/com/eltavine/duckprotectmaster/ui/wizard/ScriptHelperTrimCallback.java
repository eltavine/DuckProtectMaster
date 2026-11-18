package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.config.TrimOptions;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class ScriptHelperTrimCallback extends CallbackAdapter {
    public final ScriptHelperWizard wizard;

    public ScriptHelperTrimCallback(ScriptHelperWizard scriptHelperWizard) {
        this.wizard = scriptHelperWizard;
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.wizard.finishWizard();
    }

    public void onTrimOptionsResult(TrimOptions trimOptions1, Integer integer) throws DuckProtectException, IOException {
        ScriptHelperWizard.accessOnTrimOptionsResult(this.wizard, trimOptions1, integer);
    }

    @Override
    public void onDialogResult_v(Object object, Object object1) throws DuckProtectException, IOException {
        this.onTrimOptionsResult((TrimOptions) object, (Integer) object1);
    }
}
