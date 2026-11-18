package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ParamDialogWindowCloser extends WindowAdapter {
    public final ParameterListDialog parameterListDialog;

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        try {
            this.parameterListDialog.closeFrame();
            this.parameterListDialog.callback.onDialogCancelled();
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    public ParamDialogWindowCloser(ParameterListDialog parameterListDialog1) {
        this.parameterListDialog = parameterListDialog1;
    }
}
