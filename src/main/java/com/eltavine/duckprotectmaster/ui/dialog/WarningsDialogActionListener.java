package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class WarningsDialogActionListener implements ActionListener {
    public final ClassOpenWarningsDialog warningsDialog;

    public WarningsDialogActionListener(ClassOpenWarningsDialog classOpenWarningsDialog) {
        this.warningsDialog = classOpenWarningsDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        try {
            this.warningsDialog.closeDialog();
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }
}
