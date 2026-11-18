package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.config.ExclusionWizardSettings;
import com.eltavine.duckprotectmaster.config.ObfuscateOptions;
import com.eltavine.duckprotectmaster.exceptions.ClassFileLoadException;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectClassNotFoundException;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.obfuscator.rename.RootPackageNode;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.ui.DuckProtectMainWindow;
import com.eltavine.duckprotectmaster.ui.dialog.HelperDialogMarker;
import com.eltavine.duckprotectmaster.ui.dialog.MessageBoxDialog;
import com.eltavine.duckprotectmaster.ui.dialog.NameExclusionsDialog;
import com.eltavine.duckprotectmaster.util.DialogCallback;
import com.eltavine.duckprotectmaster.util.SystemEnvironmentConstants;
import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.io.IOException;
import java.util.List;

public abstract class ExclusionOptionsController implements HelperDialogMarker {
    public ObfuscateOptions obfuscateOptions;
    public DuckProtectMainWindow mainWindow;
    public RootPackageNode rootPackage;
    public ScriptEnvironment scriptEnvironment;
    public final ExclusionWizardSettings exclusionSettings;

    public abstract void onOptionsResult(int ba) throws DuckProtectException, IOException;

    public ExclusionOptionsController(DuckProtectMainWindow duckprotectMainWindow, RootPackageNode rootPackageNode1, ScriptEnvironment scriptEnvironment1) throws DuckProtectException, IOException {
        this.mainWindow = duckprotectMainWindow;
        this.rootPackage = rootPackageNode1;
        this.scriptEnvironment = scriptEnvironment1;
        duckprotectMainWindow.setEnabled(false);
        duckprotectMainWindow.setBusy(true);
        this.exclusionSettings = ExclusionWizardSettings.loadFromFile(SystemEnvironmentConstants.USER_DIR);
        this.showNameExclusionsDialog();
    }

    public abstract String getOperationName();

    public void onNameExclusionsResult(int ba, DialogCallback dialogCallback1) {
        if (ba == 1) {
            this.obfuscateOptions = new ObfuscateOptions(SystemEnvironmentConstants.USER_DIR, this.getOptionsFileName());
            this.exclusionSettings.saveToFile(SystemEnvironmentConstants.USER_DIR, "DuckProtect_EX.ser");
            this.showOptionsDialog("Eltavine DuckProtectMaster - " + this.getOperationName() + " Options", this.mainWindow, this.obfuscateOptions, dialogCallback1);
        }
    }

    public final void restoreMainWindow() {
        this.mainWindow.setEnabled(true);
        this.mainWindow.toFront();
        this.mainWindow.setBusy(false);
    }

    public final void showNameExclusionsDialog() throws DuckProtectException, IOException {
        OptionsDialogCallback optionsDialogCallback1 = new OptionsDialogCallback(this);
        List list1 = null;

        try {
            list1 = this.mainWindow.collectEntryPointClasses();
        } catch (DuckProtectClassNotFoundException duckprotectClassNotFoundException) {
            new MessageBoxDialog(
                    this.mainWindow,
                    "Classpath Error",
                    "Error while determining classes with main methods : Class '" + DuckProtectUtils.slashesToDots(duckprotectClassNotFoundException.getClassName()) + "' not found."
            );
        } catch (ClassFileLoadException classFileLoadException) {
            new MessageBoxDialog(
                    this.mainWindow, "File Error", "Error while determining classes with main methods : '" + classFileLoadException.getMessage() + "'"
            );
        }

        new NameExclusionsDialog(
                "Eltavine DuckProtectMaster - " + this.getOperationName() + " Name Exclusions",
                this.mainWindow,
                this.exclusionSettings,
                this.rootPackage,
                list1,
                this.scriptEnvironment,
                optionsDialogCallback1
        );
    }

    public abstract void showOptionsDialog(String string, DuckProtectMainWindow duckprotectMainWindow, ObfuscateOptions obfuscateOptions1, DialogCallback dialogCallback1);

    public abstract String getOptionsFileName();
}
