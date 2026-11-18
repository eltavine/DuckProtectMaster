package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class ObfuscateOptionsCallback extends CallbackAdapter {
    public final ObfuscateWizardFlow wizardFlow;

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.wizardFlow.restoreMainWindow();
    }

    public void onObfuscateOptionsResult(Integer integer) throws DuckProtectException, IOException {
        this.wizardFlow.onOptionsResult(integer);
    }

    public ObfuscateOptionsCallback(ObfuscateWizardFlow obfuscateWizardFlow) {
        this.wizardFlow = obfuscateWizardFlow;
    }

    @Override
    public void onDialogResult_v(Object object1, Object object) throws DuckProtectException, IOException {
        Integer integer = (Integer) object;
        this.onObfuscateOptionsResult(integer);
    }
}
