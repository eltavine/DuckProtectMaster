package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

public class ExclusionDialogCancelAction extends AbstractAction {
    public final ParameterListDialog dialog;

    public ExclusionDialogCancelAction(ParameterListDialog parameterListDialog1) {
        this.dialog = parameterListDialog1;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        try {
            if (this.isEnabled()) {
                this.dialog.cancelDialog();
            }
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }
}
