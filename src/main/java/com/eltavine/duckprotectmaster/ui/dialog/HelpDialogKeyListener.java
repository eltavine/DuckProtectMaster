package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class HelpDialogKeyListener extends KeyAdapter {
    public final ClassOpenWarningsDialog dialog;

    public HelpDialogKeyListener(ClassOpenWarningsDialog classOpenWarningsDialog) {
        this.dialog = classOpenWarningsDialog;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        try {
            if (keyEvent.getKeyCode() == 10) {
                this.dialog.closeDialog();
            }
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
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
