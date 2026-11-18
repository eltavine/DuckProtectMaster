package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.OperationStatusCallback;

import java.io.IOException;

public class BuildHelperTrimCallback extends OperationStatusCallback {
    public final BuildHelperWizard wizard;

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        if (this.isSuccessful()) {
            BuildHelperWizard.accessShowNameExclusionsDialog(this.wizard);
        } else {
            BuildHelperWizard.accessShowTrimOptionsDialog(this.wizard, this.wizard.trimOptions);
        }
    }

    public BuildHelperTrimCallback(BuildHelperWizard buildHelperWizard) {
        this.wizard = buildHelperWizard;
    }
}
