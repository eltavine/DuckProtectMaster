package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.classfile.hierarchy.DuckProtectClasspath;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class StackTraceClasspathCallback extends CallbackAdapter {
    public final StackTraceTranslateDialog translateDialog;

    public void onClasspathSelected(DuckProtectClasspath duckprotectClasspath) {
        if (duckprotectClasspath != null) {
            DuckProtectClasspath duckprotectClasspath1 = duckprotectClasspath;
            this.translateDialog.bytecodePathFld.setText(duckprotectClasspath1.getClasspath());
            this.translateDialog.bytecodePathFld.setCaretPosition(0);
        }
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
    }

    @Override
    public void onDialogResult_v(Object object, Object object1) throws DuckProtectException, IOException {
        this.onClasspathSelected((DuckProtectClasspath) object);
    }

    public StackTraceClasspathCallback(StackTraceTranslateDialog stackTraceTranslateDialog) {
        this.translateDialog = stackTraceTranslateDialog;
    }
}
