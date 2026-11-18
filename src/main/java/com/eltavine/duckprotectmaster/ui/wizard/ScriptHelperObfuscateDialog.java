package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.config.ExclusionWizardSettings;
import com.eltavine.duckprotectmaster.config.ObfuscateOptions;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.ui.DuckProtectMainWindow;
import com.eltavine.duckprotectmaster.util.DialogCallback;

public class ScriptHelperObfuscateDialog extends BuildHelperObfuscateOptionsDialog {
    public ScriptHelperObfuscateDialog(
            String string,
            DuckProtectMainWindow duckprotectMainWindow,
            ObfuscateOptions obfuscateOptions1,
            ExclusionWizardSettings exclusionWizardSettings,
            ScriptEnvironment scriptEnvironment1,
            DialogCallback dialogCallback1
    ) {
        super(
                "DuckProtect Script Helper - \"obfuscate\" Statement", string, duckprotectMainWindow, obfuscateOptions1, exclusionWizardSettings, scriptEnvironment1, dialogCallback1
        );
    }

    @Override
    public boolean openOutputChangeLog(Object object) {
        return true;
    }

    @Override
    public boolean loadInputChangeLog(Object object, Object object1) throws DuckProtectException {
        return true;
    }
}
