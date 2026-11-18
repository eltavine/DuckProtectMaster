package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.classfile.hierarchy.DuckProtectClasspath;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class ScriptHelperCallback extends CallbackAdapter {
    public final ScriptHelperWizard wizard;

    @Override
    public void onDialogResult_v(Object object, Object object1) throws DuckProtectException, IOException {
        this.onClasspathResult((DuckProtectClasspath) object, (Integer) object1);
    }

    public void onClasspathResult(DuckProtectClasspath duckprotectClasspath, Integer integer) {
        ScriptHelperWizard.accessOnClasspathResult(this.wizard, duckprotectClasspath, integer);
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.wizard.finishWizard();
    }

    public ScriptHelperCallback(ScriptHelperWizard scriptHelperWizard) {
        this.wizard = scriptHelperWizard;
    }
}
