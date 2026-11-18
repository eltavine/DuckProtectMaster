package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.GuiResources;
import com.eltavine.duckprotectmaster.config.ObfuscateOptions;
import com.eltavine.duckprotectmaster.config.ReferenceObfIncludeStore;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.obfuscator.rename.RootPackageNode;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.ui.OperationStatusCallback;
import com.eltavine.duckprotectmaster.ui.DuckProtectMainWindow;
import com.eltavine.duckprotectmaster.ui.dialog.InclusionParametersDialog;
import com.eltavine.duckprotectmaster.ui.dialog.ObfuscateOptionsDialog;
import com.eltavine.duckprotectmaster.util.DialogCallback;
import com.eltavine.duckprotectmaster.util.SystemEnvironmentConstants;

import java.io.IOException;
import java.util.List;

public class ObfuscateWizardFlow extends ExclusionOptionsController {
    public ReferenceObfIncludeStore referenceIncludeStore;

    public void onReferenceInclusionsResult(int ba) throws DuckProtectException, IOException {
        this.referenceIncludeStore.saveToFile(SystemEnvironmentConstants.USER_DIR, "DuckProtect_OB_REF.ser");
        if (ba == 1) {
            this.restoreMainWindow();
            DuckProtectMainWindow duckprotectMainWindow = super.mainWindow;
            List list1 = super.exclusionSettings.getEntryList();
            List list2;
            ObfuscateOptions obfuscateOptions1;
            if (this.referenceIncludeStore == null) {
                list2 = null;
                obfuscateOptions1 = super.obfuscateOptions;
            } else {
                list2 = this.referenceIncludeStore.getEntryList();
                obfuscateOptions1 = super.obfuscateOptions;
            }

            duckprotectMainWindow.startObfuscation(list1, list2, obfuscateOptions1, super.scriptEnvironment, (OperationStatusCallback) null);
        } else if (ba == 2 || ba == 5) {
            ObfuscateOptionsCallback obfuscateOptionsCallback = new ObfuscateOptionsCallback(this);
            this.showOptionsDialog(
                    "Eltavine DuckProtectMaster - " + this.getOperationName() + " Options", super.mainWindow, super.obfuscateOptions, obfuscateOptionsCallback
            );
        }
    }

    @Override
    public String getOperationName() {
        return "Obfuscate";
    }

    @Override
    public void showOptionsDialog(String string, DuckProtectMainWindow duckprotectMainWindow, ObfuscateOptions obfuscateOptions1, DialogCallback dialogCallback1) {
        new ObfuscateOptionsDialog(
                string,
                GuiResources.getTooltipText("PERFORM_OBFUSCATE"),
                duckprotectMainWindow,
                obfuscateOptions1,
                super.exclusionSettings,
                super.scriptEnvironment,
                dialogCallback1
        );
    }

    public void showReferenceInclusionsDialog(DuckProtectMainWindow duckprotectMainWindow, DialogCallback dialogCallback1) throws DuckProtectException, IOException {
        this.referenceIncludeStore = ReferenceObfIncludeStore.loadFromFile(SystemEnvironmentConstants.USER_DIR);
        new InclusionParametersDialog(
                "Eltavine DuckProtectMaster - Reference Obfuscation Inclusions", duckprotectMainWindow, this.referenceIncludeStore, super.scriptEnvironment, dialogCallback1
        );
    }

    @Override
    public String getOptionsFileName() {
        return "DuckProtect_SO.ser";
    }

    public static void accessOnReferenceInclusionsResult(ObfuscateWizardFlow obfuscateWizardFlow, Integer integer) throws DuckProtectException, IOException {
        obfuscateWizardFlow.onReferenceInclusionsResult(integer);
    }

    @Override
    public void onOptionsResult(int ba) throws DuckProtectException, IOException {
        if (ba == 1) {
            super.obfuscateOptions.saveToFile(SystemEnvironmentConstants.USER_DIR);
            if (super.obfuscateOptions.aj == 1) {
                ReferenceInclusionsCallback referenceInclusionsCallback = new ReferenceInclusionsCallback(this);
                this.showReferenceInclusionsDialog(super.mainWindow, referenceInclusionsCallback);
            } else {
                this.referenceIncludeStore = null;
                this.restoreMainWindow();
                DuckProtectMainWindow duckprotectMainWindow = super.mainWindow;
                List list1 = super.exclusionSettings.getEntryList();
                Object object = null;
                ScriptEnvironment scriptEnvironment1 = super.scriptEnvironment;
                ObfuscateOptions obfuscateOptions1 = super.obfuscateOptions;
                duckprotectMainWindow.startObfuscation(list1, (List) null, obfuscateOptions1, scriptEnvironment1, (OperationStatusCallback) object);
            }
        } else {
            this.showNameExclusionsDialog();
        }
    }

    public ObfuscateWizardFlow(DuckProtectMainWindow duckprotectMainWindow, RootPackageNode rootPackageNode1, ScriptEnvironment scriptEnvironment1) throws DuckProtectException, IOException {
        super(duckprotectMainWindow, rootPackageNode1, scriptEnvironment1);
    }
}
