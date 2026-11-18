package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

public class ObfuscateOptionsEscapeAction extends AbstractAction {
    public final ObfuscateOptionsDialogBase obfuscateOptionsDialog;

    public ObfuscateOptionsEscapeAction(ObfuscateOptionsDialogBase obfuscateOptionsDialogBase) {
        this.obfuscateOptionsDialog = obfuscateOptionsDialogBase;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        try {
            if (this.obfuscateOptionsDialog.isEnabled()) {
                this.obfuscateOptionsDialog.cancelOptions();
            }
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }
}
