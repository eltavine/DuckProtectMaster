package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.OperationStatusCallback;

import java.io.IOException;

public class BuildHelperOpeningCallback extends OperationStatusCallback {
    public final BuildHelperWizard wizard;

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.wizard.finishWizard();
    }

    public BuildHelperOpeningCallback(BuildHelperWizard buildHelperWizard) {
        this.wizard = buildHelperWizard;
    }

    public void onOpeningInfoResult(Integer integer) throws DuckProtectException, IOException {
        BuildHelperWizard.accessOnOpeningInfoResult(this.wizard, integer);
    }

    @Override
    public void onDialogResult(Object object) throws DuckProtectException, IOException {
        this.onOpeningInfoResult((Integer) object);
    }
}
