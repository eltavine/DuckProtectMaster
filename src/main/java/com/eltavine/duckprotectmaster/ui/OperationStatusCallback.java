package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.util.DialogCallback;

import java.io.IOException;

public class OperationStatusCallback implements DialogCallback {
    public String statusMessage;
    public boolean successful = true;

    public boolean isSuccessful() {
        return this.successful;
    }

    public void setStatus(String string) {
        this.successful = false;
        this.statusMessage = string;
    }

    @Override
    public void onDialogResult(Object object, Object object1, Object object2, Object object3, Object object4, Object object5) throws DuckProtectException, IOException {
    }

    @Override
    public void onDialogResult(Object object, Object object1) {
    }

    @Override
    public void onDialogResult_v(Object object, Object object1) throws DuckProtectException, IOException {
    }

    @Override
    public void onDialogResult(Object object) throws DuckProtectException, IOException {
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
    }

    public String getStatusMessage() {
        return this.statusMessage;
    }

    @Override
    public void onDialogResult(Object object, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) throws DuckProtectException, IOException {
    }
}
