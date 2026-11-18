package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.awt.event.ActionEvent;
import java.io.IOException;

public interface PropertyEditListener {
    void onEditAction(ActionEvent actionEvent) throws DuckProtectException, IOException;

    void onEditTextChanged(String string);
}
