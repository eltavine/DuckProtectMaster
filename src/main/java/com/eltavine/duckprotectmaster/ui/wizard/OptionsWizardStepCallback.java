package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class OptionsWizardStepCallback extends CallbackAdapter {
    public final OptionsDialogCallback optionsDialogCallback;

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.optionsDialogCallback.controller.restoreMainWindow();
    }

    @Override
    public void onDialogResult_v(Object object1, Object object) throws DuckProtectException, IOException {
        Integer integer = (Integer) object;
        this.onOptionsResult(integer);
    }

    public void onOptionsResult(Integer integer) throws DuckProtectException, IOException {
        this.optionsDialogCallback.controller.onOptionsResult(integer);
    }

    public OptionsWizardStepCallback(OptionsDialogCallback optionsDialogCallback1) {
        this.optionsDialogCallback = optionsDialogCallback1;
    }
}
