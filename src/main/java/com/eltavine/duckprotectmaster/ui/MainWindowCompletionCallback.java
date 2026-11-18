package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.util.DialogCallback;

import java.io.IOException;

public class MainWindowCompletionCallback extends CallbackAdapter {
    public final DuckProtectMainWindow mainWindow;
    public final DialogCallback dialogCallback;

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.mainWindow.restoreDefaultCursor();
        if (this.dialogCallback == null) {
            this.mainWindow.setBusy(false);
        }
    }

    public MainWindowCompletionCallback(DuckProtectMainWindow duckprotectMainWindow, DialogCallback dialogCallback1) {
        this.mainWindow = duckprotectMainWindow;
        this.dialogCallback = dialogCallback1;
    }
}
