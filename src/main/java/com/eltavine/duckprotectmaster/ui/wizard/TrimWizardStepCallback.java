package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.config.TrimOptions;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class TrimWizardStepCallback extends CallbackAdapter {
    public final TrimWizardMainClassCallback parentCallback;

    @Override
    public void onDialogResult_v(Object object, Object object1) throws DuckProtectException, IOException {
        this.handleTrimOptionsResult((TrimOptions) object, (Integer) object1);
    }

    public void handleTrimOptionsResult(TrimOptions trimOptions1, Integer integer) throws DuckProtectException, IOException {
        this.parentCallback.controller.onTrimOptionsClosed(trimOptions1, integer);
    }

    public TrimWizardStepCallback(TrimWizardMainClassCallback trimWizardMainClassCallback) {
        this.parentCallback = trimWizardMainClassCallback;
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.parentCallback.controller.restoreMainWindow();
    }
}
