package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.OperationStatusCallback;
import com.eltavine.duckprotectmaster.ui.dialog.CopyableMessageDialog;

import java.io.IOException;

public class BuildHelperOpenCallback extends OperationStatusCallback {
    public final BuildHelperWizard wizard;

    public BuildHelperOpenCallback(BuildHelperWizard buildHelperWizard) {
        this.wizard = buildHelperWizard;
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        if (this.isSuccessful()) {
            BuildHelperWizard.accessShowOpeningInfo(this.wizard);
        } else {
            String string = this.getStatusMessage() != null ? " : " + this.getStatusMessage() + "." : "";
            new CopyableMessageDialog(
                    this.wizard.mainWindow,
                    "Serious Error",
                    "Class not found.",
                    "Error while opening classes."
                            + string
                            + " Cannot proceed to next step. Please adjust your "
                            + "Eltavine DuckProtectMaster"
                            + " classpath or class file selections."
            );
            BuildHelperWizard.accessShowOpenClassesDialog(this.wizard, this.wizard.inputRoots);
        }
    }
}
