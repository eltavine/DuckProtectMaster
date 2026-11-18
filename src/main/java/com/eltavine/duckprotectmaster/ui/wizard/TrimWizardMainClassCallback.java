package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class TrimWizardMainClassCallback extends CallbackAdapter {
    public final TrimWizardController controller;

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.controller.restoreMainWindow();
    }

    public TrimWizardMainClassCallback(TrimWizardController trimWizardController) {
        this.controller = trimWizardController;
    }

    public void handleExclusionsResult(Integer integer) {
        TrimWizardStepCallback trimWizardStepCallback = new TrimWizardStepCallback(this);
        TrimWizardStepCallback trimWizardStepCallback1 = trimWizardStepCallback;
        this.controller.onTrimExclusionsClosed(integer, trimWizardStepCallback1);
    }

    @Override
    public void onDialogResult(Object object) throws DuckProtectException, IOException {
        this.handleExclusionsResult((Integer) object);
    }
}
