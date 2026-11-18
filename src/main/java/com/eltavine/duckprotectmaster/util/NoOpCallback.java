package com.eltavine.duckprotectmaster.util;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.DefaultNoOpCallback;

import java.io.IOException;

public class NoOpCallback implements DialogCallback {
    public static NoOpCallback instance = new DefaultNoOpCallback();

    @Override
    public void onDialogResult_v(Object object, Object object1) throws DuckProtectException, IOException {
    }

    @Override
    public void onDialogResult(Object object, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) throws DuckProtectException, IOException {
    }

    @Override
    public void onDialogResult(Object object) throws DuckProtectException, IOException {
    }

    @Override
    public void onDialogResult(Object object, Object object1) {
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
    }

    @Override
    public void onDialogResult(Object object, Object object1, Object object2, Object object3, Object object4, Object object5) throws DuckProtectException, IOException {
    }

    public static NoOpCallback getInstance() {
        return instance;
    }
}
