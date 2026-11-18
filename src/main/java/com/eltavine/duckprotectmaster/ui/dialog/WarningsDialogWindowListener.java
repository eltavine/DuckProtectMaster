package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.ui.component.SwingUtils;
import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class WarningsDialogWindowListener extends WindowAdapter {
    public final ClassOpenWarningsDialog warningsDialog;

    @Override
    public void windowClosed(WindowEvent windowEvent) {
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        try {
            this.warningsDialog.closeDialog();
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    public WarningsDialogWindowListener(ClassOpenWarningsDialog classOpenWarningsDialog) {
        this.warningsDialog = classOpenWarningsDialog;
    }

    @Override
    public void windowActivated(WindowEvent windowEvent) {
        SwingUtils.requestFocusOnEdt(this.warningsDialog.okBtn);
    }
}
