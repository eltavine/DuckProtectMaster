package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;
import com.eltavine.duckprotectmaster.ui.DuckProtectMainWindow;

import java.io.IOException;

public class HelperChoiceCallback extends CallbackAdapter {
    public final DuckProtectMainWindow mainWindow;

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.mainWindow.setBusy(false);
        this.mainWindow.restoreDefaultCursor();
    }

    @Override
    public void onDialogResult(Object object) throws DuckProtectException, IOException {
        this.startChosenHelper((Integer) object);
    }

    public void startChosenHelper(int ba) {
        this.mainWindow.restoreDefaultCursor();
        if (ba == 1) {
            ScriptEnvironment scriptEnvironment1 = this.mainWindow.createScriptEnvironment();
            new BuildHelperWizard(this.mainWindow, scriptEnvironment1, DuckProtectMainWindow.getUserPreferences(this.mainWindow));
        } else if (ba == 2) {
            new OpenDialogHelper(this.mainWindow, DuckProtectMainWindow.getUserPreferences(this.mainWindow));
        }
    }

    public HelperChoiceCallback(DuckProtectMainWindow duckprotectMainWindow) {
        this.mainWindow = duckprotectMainWindow;
    }
}
