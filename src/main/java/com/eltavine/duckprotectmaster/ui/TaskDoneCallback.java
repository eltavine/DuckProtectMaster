package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class TaskDoneCallback extends CallbackAdapter {
    public final DuckProtectMainWindow mainWindow;
    public final OperationStatusCallback statusCallback;

    public TaskDoneCallback(DuckProtectMainWindow duckprotectMainWindow, OperationStatusCallback operationStatusCallback) {
        this.mainWindow = duckprotectMainWindow;
        this.statusCallback = operationStatusCallback;
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.mainWindow.restoreDefaultCursor();
        DuckProtectMainWindow.getStatusHolder(this.mainWindow).setValue(" ");
        if (this.statusCallback == null) {
            this.mainWindow.setBusy(false);
        }
    }
}
