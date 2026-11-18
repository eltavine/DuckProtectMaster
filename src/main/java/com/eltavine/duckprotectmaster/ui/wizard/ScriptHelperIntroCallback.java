package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class ScriptHelperIntroCallback extends CallbackAdapter {
    public final ScriptHelperWizard wizard;

    public void onIntroResult() {
        ScriptHelperWizard.accessShowClasspathStep(this.wizard);
    }

    @Override
    public void onDialogResult(Object object) throws DuckProtectException, IOException {
        this.onIntroResult();
    }

    public ScriptHelperIntroCallback(ScriptHelperWizard scriptHelperWizard) {
        this.wizard = scriptHelperWizard;
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.wizard.finishWizard();
    }
}
