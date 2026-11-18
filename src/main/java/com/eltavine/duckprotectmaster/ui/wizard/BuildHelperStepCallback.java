package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class BuildHelperStepCallback extends CallbackAdapter {
    public final BuildHelperWizard wizard;

    public void onReferenceInclusionsResult(Integer integer) throws DuckProtectException, IOException {
        this.wizard.onReferenceInclusionsResult(integer);
    }

    @Override
    public void onDialogResult(Object object) throws DuckProtectException, IOException {
        this.onReferenceInclusionsResult((Integer) object);
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.wizard.finishWizard();
    }

    public BuildHelperStepCallback(BuildHelperWizard buildHelperWizard) {
        this.wizard = buildHelperWizard;
    }
}
