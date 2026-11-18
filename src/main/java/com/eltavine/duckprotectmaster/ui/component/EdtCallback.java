package com.eltavine.duckprotectmaster.ui.component;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public interface EdtCallback {
    void handleChangeOnEdt(Object object, Object object1, Object object2, Object object3) throws DuckProtectException, IOException;
}
