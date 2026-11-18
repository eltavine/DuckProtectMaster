package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.config.TrimOptions;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class BuildHelperTrimOptionsCallback extends CallbackAdapter {
    public final BuildHelperWizard wizard;

    public BuildHelperTrimOptionsCallback(BuildHelperWizard buildHelperWizard) {
        this.wizard = buildHelperWizard;
    }

    @Override
    public void onDialogResult_v(Object object, Object object1) throws DuckProtectException, IOException {
        this.onTrimOptionsResult((TrimOptions) object, (Integer) object1);
    }

    public void onTrimOptionsResult(TrimOptions trimOptions1, Integer integer) throws DuckProtectException, IOException {
        BuildHelperWizard.accessOnTrimOptionsResult(this.wizard, trimOptions1, integer);
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.wizard.finishWizard();
    }
}
