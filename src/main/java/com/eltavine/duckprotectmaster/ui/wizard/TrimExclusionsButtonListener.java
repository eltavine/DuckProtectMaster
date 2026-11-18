package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TrimExclusionsButtonListener implements ActionListener {
    public final TrimExclusionsWizardDialog dialog;

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        try {
            Object object = actionEvent.getSource();
            if (object == this.dialog.previousBtn) {
                this.dialog.goToPreviousStep();
            } else if (object == this.dialog.okBtn) {
                this.dialog.acceptParameters();
            } else if (object == this.dialog.testBtn) {
                this.dialog.runTestTrim();
            } else if (object == this.dialog.skipBtn) {
                this.dialog.skipStep();
            } else if (object == this.dialog.cancelBtn) {
                this.dialog.cancelDialog();
            } else if (object == this.dialog.helpBtn) {
                this.dialog.showHelp();
            }
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    public TrimExclusionsButtonListener(TrimExclusionsWizardDialog trimExclusionsWizardDialog) {
        this.dialog = trimExclusionsWizardDialog;
    }
}
