package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;
import com.eltavine.duckprotectmaster.util.DialogCallback;

import java.io.IOException;

public class ScriptHelperMainClassesCallback extends CallbackAdapter {
    public final ScriptHelperWizard wizard;

    @Override
    public void onDialogResult(Object object) throws DuckProtectException, IOException {
        this.onMainClassesFound((DialogCallback) object);
    }

    public void onMainClassesFound(DialogCallback dialogCallback1) throws DuckProtectException, IOException {
        ScriptHelperWizard.accessShowTrimExcludeDialog(this.wizard, dialogCallback1);
    }

    public ScriptHelperMainClassesCallback(ScriptHelperWizard scriptHelperWizard) {
        this.wizard = scriptHelperWizard;
    }
}
