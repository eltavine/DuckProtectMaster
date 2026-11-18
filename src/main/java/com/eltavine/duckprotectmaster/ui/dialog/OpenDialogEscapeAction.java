package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

public class OpenDialogEscapeAction extends AbstractAction {
    public final OpenClassesDialog openClassesDialog;

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        try {
            if (this.openClassesDialog.isEnabled()) {
                this.openClassesDialog.cancelOpen();
            }
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    public OpenDialogEscapeAction(OpenClassesDialog openClassesDialog1) {
        this.openClassesDialog = openClassesDialog1;
    }
}
