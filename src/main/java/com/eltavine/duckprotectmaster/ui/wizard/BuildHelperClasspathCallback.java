package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.classfile.hierarchy.DuckProtectClasspath;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class BuildHelperClasspathCallback extends CallbackAdapter {
    public final BuildHelperWizard wizard;

    public void onClasspathResult(DuckProtectClasspath duckprotectClasspath, Integer integer) {
        BuildHelperWizard.accessOnClasspathResult(this.wizard, duckprotectClasspath, integer);
    }

    public BuildHelperClasspathCallback(BuildHelperWizard buildHelperWizard) {
        this.wizard = buildHelperWizard;
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.wizard.finishWizard();
    }

    @Override
    public void onDialogResult_v(Object object, Object object1) throws DuckProtectException, IOException {
        this.onClasspathResult((DuckProtectClasspath) object, (Integer) object1);
    }
}
