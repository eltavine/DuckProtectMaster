package com.eltavine.duckprotectmaster.util;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public interface DialogCallback {
    void onDialogCancelled() throws DuckProtectException, IOException;

    void onDialogResult(Object object, Object object1, Object object2, Object object3, Object object4, Object object5) throws DuckProtectException, IOException;

    void onDialogResult(Object object) throws DuckProtectException, IOException;

    void onDialogResult_v(Object object, Object object1) throws DuckProtectException, IOException;

    void onDialogResult(Object object, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) throws DuckProtectException, IOException;

    void onDialogResult(Object object, Object object1);
}
