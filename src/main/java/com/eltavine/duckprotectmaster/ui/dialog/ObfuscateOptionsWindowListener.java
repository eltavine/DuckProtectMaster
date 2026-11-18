package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ObfuscateOptionsWindowListener extends WindowAdapter {
    public final ObfuscateOptionsDialogBase obfuscateOptionsDialog;

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        try {
            this.obfuscateOptionsDialog.closeFrame();
            this.obfuscateOptionsDialog.callback.onDialogCancelled();
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    public ObfuscateOptionsWindowListener(ObfuscateOptionsDialogBase obfuscateOptionsDialogBase) {
        this.obfuscateOptionsDialog = obfuscateOptionsDialogBase;
    }
}
