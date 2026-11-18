package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class TrimOptionsWindowCloser extends WindowAdapter {
    public final DeleteAttributesDialog deleteAttributesDialog;

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        try {
            this.deleteAttributesDialog.closeFrame();
            this.deleteAttributesDialog.dialogCallback.onDialogCancelled();
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    public TrimOptionsWindowCloser(DeleteAttributesDialog deleteAttributesDialog1) {
        this.deleteAttributesDialog = deleteAttributesDialog1;
    }
}
