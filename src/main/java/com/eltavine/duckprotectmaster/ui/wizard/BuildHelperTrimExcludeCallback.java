package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class BuildHelperTrimExcludeCallback extends CallbackAdapter {
    public final BuildHelperWizard wizard;

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.wizard.finishWizard();
    }

    public BuildHelperTrimExcludeCallback(BuildHelperWizard buildHelperWizard) {
        this.wizard = buildHelperWizard;
    }

    @Override
    public void onDialogResult(Object object) throws DuckProtectException, IOException {
        this.onTrimExclusionsResult((Integer) object);
    }

    public void onTrimExclusionsResult(Integer integer) {
        BuildHelperWizard.accessOnTrimExclusionsResult(this.wizard, integer);
    }
}
