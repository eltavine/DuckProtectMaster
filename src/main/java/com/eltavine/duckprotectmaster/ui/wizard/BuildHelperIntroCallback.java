package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class BuildHelperIntroCallback extends CallbackAdapter {
    public final BuildHelperWizard wizard;

    public BuildHelperIntroCallback(BuildHelperWizard buildHelperWizard) {
        this.wizard = buildHelperWizard;
    }

    public void onIntroResult() {
        BuildHelperWizard.accessShowClasspathStep(this.wizard);
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.wizard.finishWizard();
    }

    @Override
    public void onDialogResult(Object object) throws DuckProtectException, IOException {
        this.onIntroResult();
    }
}
