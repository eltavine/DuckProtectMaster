package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

public class TrimOptionsAction extends AbstractAction {
    public final DeleteAttributesDialog deleteAttributesDialog;

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        try {
            if (this.deleteAttributesDialog.isEnabled()) {
                this.deleteAttributesDialog.onCancel();
            }
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    public TrimOptionsAction(DeleteAttributesDialog deleteAttributesDialog1) {
        this.deleteAttributesDialog = deleteAttributesDialog1;
    }
}
