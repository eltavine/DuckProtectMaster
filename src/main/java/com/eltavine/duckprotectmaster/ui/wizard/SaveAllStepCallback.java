package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.File;
import java.io.IOException;

public class SaveAllStepCallback extends CallbackAdapter {
    public final ScriptHelperWizard wizard;

    public void onSaveAllResult(File file1, Integer integer) throws DuckProtectException, IOException {
        ScriptHelperWizard.accessOnSaveAllResult(this.wizard, file1, integer);
    }

    public SaveAllStepCallback(ScriptHelperWizard scriptHelperWizard) {
        this.wizard = scriptHelperWizard;
    }

    @Override
    public void onDialogResult_v(Object object, Object object1) throws DuckProtectException, IOException {
        this.onSaveAllResult((File) object, (Integer) object1);
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.wizard.finishWizard();
    }
}
