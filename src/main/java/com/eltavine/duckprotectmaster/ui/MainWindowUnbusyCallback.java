package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class MainWindowUnbusyCallback extends CallbackAdapter {
    public final DuckProtectMainWindow mainWindow;

    public MainWindowUnbusyCallback(DuckProtectMainWindow duckprotectMainWindow) {
        this.mainWindow = duckprotectMainWindow;
    }

    public void clearBusyState() {
        this.mainWindow.setBusy(false);
    }

    @Override
    public void onDialogResult_v(Object object, Object object1) throws DuckProtectException, IOException {
        this.clearBusyState();
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.mainWindow.setBusy(false);
    }
}
