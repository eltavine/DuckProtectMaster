package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class EvaluationDialogWindowListener extends WindowAdapter {
    public final EvaluationLicenseDialog dialog;

    public EvaluationDialogWindowListener(EvaluationLicenseDialog evaluationLicenseDialog) {
        this.dialog = evaluationLicenseDialog;
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        try {
            this.dialog.closeDialog();
            this.dialog.dialogCallback.onDialogCancelled();
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }
}
