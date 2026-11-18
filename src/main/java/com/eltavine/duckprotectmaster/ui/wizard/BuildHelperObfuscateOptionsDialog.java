package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.GuiResources;
import com.eltavine.duckprotectmaster.config.ExclusionWizardSettings;
import com.eltavine.duckprotectmaster.config.ObfuscateOptions;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.ui.DuckProtectMainWindow;
import com.eltavine.duckprotectmaster.ui.dialog.ObfuscateOptionsDialog;
import com.eltavine.duckprotectmaster.util.DialogCallback;

import javax.swing.JButton;

public class BuildHelperObfuscateOptionsDialog extends ObfuscateOptionsDialog {
    public BuildHelperObfuscateOptionsDialog(
            String string,
            String string1,
            DuckProtectMainWindow duckprotectMainWindow,
            ObfuscateOptions obfuscateOptions1,
            ExclusionWizardSettings exclusionWizardSettings,
            ScriptEnvironment scriptEnvironment1,
            DialogCallback dialogCallback1
    ) {
        super(string, string1, duckprotectMainWindow, obfuscateOptions1, exclusionWizardSettings, scriptEnvironment1, dialogCallback1);
    }

    @Override
    public void createButtons(String string) {
        super.previousBtn = new JButton("Previous");
        super.previousBtn.setToolTipText(GuiResources.getTooltipText("PREVIOUS_SCREEN"));
        super.okBtn = new JButton("Next");
        super.okBtn.setToolTipText(string);
        super.cancelBtn = new JButton("Cancel");
        super.cancelBtn.setToolTipText(GuiResources.getTooltipText("CANCEL_DIALOG"));
        super.helpBtn = new JButton("Help");
        super.helpBtn.setToolTipText(GuiResources.getTooltipText("SCREEN_HELP"));
    }
}
