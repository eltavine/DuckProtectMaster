package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.DuckProtectMaster;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.util.NoOpCallback;

import java.awt.Frame;
import java.io.IOException;

public class StartupDialogCallback extends NoOpCallback {
    public final DuckProtectMaster application;

    public StartupDialogCallback(DuckProtectMaster duckProtectMaster) {
        this.application = duckProtectMaster;
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        System.exit(0);
    }

    @Override
    public void onDialogResult(Object object) throws DuckProtectException, IOException {
        this.startMainWindow((Frame) object);
    }

    public void startMainWindow(Frame frame1) throws DuckProtectException, IOException {
        this.application.showMainWindow((DuckProtectMainWindow) frame1);
    }
}
