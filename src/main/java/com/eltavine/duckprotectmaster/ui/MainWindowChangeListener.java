package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.util.ObservableModel;

import java.io.IOException;

public interface MainWindowChangeListener {
    void handleObservedChange(ObservableModel observableModel1, Object object, Object object1, Object object2) throws DuckProtectException, IOException;
}
