package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.OperationStatusCallback;

import java.io.IOException;

public class BuildHelperSaveStepCallback extends OperationStatusCallback {
    public final BuildHelperWizard wizard;

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        if (this.wizard.saveDirectory == null) {
            this.wizard.showDefaultSaveDialog();
        } else {
            this.wizard.showSaveDialog(this.wizard.saveDirectory);
        }
    }

    public BuildHelperSaveStepCallback(BuildHelperWizard buildHelperWizard) {
        this.wizard = buildHelperWizard;
    }
}
