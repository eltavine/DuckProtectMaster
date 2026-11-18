package com.eltavine.duckprotectmaster.util;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public interface NodeVisitor {
    void handleObservedChange(ObservableModel observableModel1, Object object, Object object1, Object object2) throws DuckProtectException, IOException;
}
