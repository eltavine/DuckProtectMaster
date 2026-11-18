package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class NameExclusionsStepCallback extends CallbackAdapter {
    public final BuildHelperWizard wizard;

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.wizard.finishWizard();
    }

    public void onNameExclusionsResult(Integer integer) {
        BuildHelperWizard.accessOnNameExclusionsResult(this.wizard, integer);
    }

    public NameExclusionsStepCallback(BuildHelperWizard buildHelperWizard) {
        this.wizard = buildHelperWizard;
    }

    @Override
    public void onDialogResult(Object object) throws DuckProtectException, IOException {
        this.onNameExclusionsResult((Integer) object);
    }
}
