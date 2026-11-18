package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class AboutDialogEnterKeyListener extends KeyAdapter {
    public final AboutDialog aboutDialog;

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        try {
            if (keyEvent.getKeyCode() == 10) {
                this.aboutDialog.closeDialog();
            }
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    public AboutDialogEnterKeyListener(AboutDialog aboutDialog1) {
        this.aboutDialog = aboutDialog1;
    }

    static {
        try {
            staticInit();
        } catch (Exception exception) {
            throw new ExceptionInInitializerError(exception);
        }
    }

    private static void staticInit() {
    }
}
