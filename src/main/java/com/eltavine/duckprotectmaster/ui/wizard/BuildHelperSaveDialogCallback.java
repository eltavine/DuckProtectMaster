package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.File;
import java.io.IOException;

public class BuildHelperSaveDialogCallback extends CallbackAdapter {
    public final BuildHelperWizard wizard;

    @Override
    public void onDialogResult_v(Object object, Object object1) throws DuckProtectException, IOException {
        this.onSaveDirectoryResult((File) object, (Integer) object1);
    }

    public BuildHelperSaveDialogCallback(BuildHelperWizard buildHelperWizard) {
        this.wizard = buildHelperWizard;
    }

    public void onSaveDirectoryResult(File file1, Integer integer) {
        BuildHelperWizard.accessOnSaveDirectoryResult(this.wizard, file1, integer);
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.wizard.finishWizard();
    }
}
