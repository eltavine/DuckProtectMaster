package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class BuildHelperCallback extends CallbackAdapter {
    public final BuildHelperWizard wizard;

    public void onScriptDialogResult(Integer integer) {
        BuildHelperWizard.accessOnScriptDialogResult(this.wizard, integer);
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.wizard.finishWizard();
    }

    @Override
    public void onDialogResult(Object object) throws DuckProtectException, IOException {
        this.onScriptDialogResult((Integer) object);
    }

    public BuildHelperCallback(BuildHelperWizard buildHelperWizard) {
        this.wizard = buildHelperWizard;
    }
}
