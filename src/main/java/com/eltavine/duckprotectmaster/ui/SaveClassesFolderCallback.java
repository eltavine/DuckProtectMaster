package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.util.DialogCallback;

import java.io.File;
import java.io.IOException;

public class SaveClassesFolderCallback extends CallbackAdapter {
    public final DuckProtectMainWindow mainWindow;

    @Override
    public void onDialogResult_v(Object object, Object object1) throws DuckProtectException, IOException {
        this.saveToFolder((File) object);
    }

    public SaveClassesFolderCallback(DuckProtectMainWindow duckprotectMainWindow) {
        this.mainWindow = duckprotectMainWindow;
    }

    public void ignoreResult() {
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.mainWindow.setBusy(false);
    }

    public void saveToFolder(File file1) {
        if (file1 != null) {
            this.mainWindow.saveClasses(file1, (DialogCallback) null);
        }
    }

    @Override
    public void onDialogResult(Object object) throws DuckProtectException, IOException {
        this.ignoreResult();
    }
}
