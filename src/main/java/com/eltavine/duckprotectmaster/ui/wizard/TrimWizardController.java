package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.GuiResources;
import com.eltavine.duckprotectmaster.classfile.hierarchy.ClassRepository;
import com.eltavine.duckprotectmaster.config.TrimExcludeSettings;
import com.eltavine.duckprotectmaster.config.TrimOptions;
import com.eltavine.duckprotectmaster.exceptions.ClassFileLoadException;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectClassNotFoundException;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.ui.OperationStatusCallback;
import com.eltavine.duckprotectmaster.ui.DuckProtectMainWindow;
import com.eltavine.duckprotectmaster.ui.dialog.DeleteAttributesDialog;
import com.eltavine.duckprotectmaster.ui.dialog.HelperDialogMarker;
import com.eltavine.duckprotectmaster.ui.dialog.MessageBoxDialog;
import com.eltavine.duckprotectmaster.ui.dialog.TrimExclusionsDialog;
import com.eltavine.duckprotectmaster.util.DialogCallback;
import com.eltavine.duckprotectmaster.util.SystemEnvironmentConstants;
import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.io.IOException;
import java.util.List;

public class TrimWizardController implements HelperDialogMarker {
    public final TrimOptions trimOptions = new TrimOptions(SystemEnvironmentConstants.USER_DIR);
    public DuckProtectMainWindow mainWindow;
    public ClassRepository classRepository;
    public ScriptEnvironment scriptEnvironment;
    public final TrimExcludeSettings trimExcludeSettings;

    public void onTrimExclusionsClosed(int ba, DialogCallback dialogCallback1) {
        if (ba == 1) {
            this.trimExcludeSettings.saveToFile(SystemEnvironmentConstants.USER_DIR, "DuckProtect_TEX.ser");
            this.showTrimOptionsDialog(this.mainWindow, this.trimOptions, dialogCallback1);
        }
    }

    public void restoreMainWindow() {
        this.mainWindow.setEnabled(true);
        this.mainWindow.toFront();
        this.mainWindow.setBusy(false);
    }

    public void showTrimOptionsDialog(DuckProtectMainWindow duckprotectMainWindow, TrimOptions trimOptions1, DialogCallback dialogCallback1) {
        new DeleteAttributesDialog(
                "Eltavine DuckProtectMaster - Trim Options", "OK", GuiResources.getTooltipText("PERFORM_TRIM"), duckprotectMainWindow, trimOptions1, dialogCallback1
        );
    }

    public void onTrimOptionsClosed(TrimOptions trimOptions1, int ba) throws DuckProtectException, IOException {
        trimOptions1.saveToFile(SystemEnvironmentConstants.USER_DIR);
        if (ba == 1) {
            this.restoreMainWindow();
            this.mainWindow.startTrim(this.trimExcludeSettings.getEntryList(), trimOptions1, this.scriptEnvironment, (OperationStatusCallback) null);
        } else {
            this.showTrimExclusionsDialog();
        }
    }

    public TrimWizardController(DuckProtectMainWindow duckprotectMainWindow, ClassRepository classRepository1, ScriptEnvironment scriptEnvironment1) throws DuckProtectException, IOException {
        this.mainWindow = duckprotectMainWindow;
        this.classRepository = classRepository1;
        this.scriptEnvironment = scriptEnvironment1;
        duckprotectMainWindow.setEnabled(false);
        duckprotectMainWindow.setBusy(true);
        this.trimExcludeSettings = TrimExcludeSettings.loadFromFile(SystemEnvironmentConstants.USER_DIR);
        this.showTrimExclusionsDialog();
    }

    public void showTrimExclusionsDialog() throws DuckProtectException, IOException {
        TrimWizardMainClassCallback trimWizardMainClassCallback = new TrimWizardMainClassCallback(this);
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

        new TrimExclusionsDialog(
                this.mainWindow, list1, this.trimExcludeSettings, this.classRepository, this.trimOptions, this.scriptEnvironment, trimWizardMainClassCallback
        );
    }
}
