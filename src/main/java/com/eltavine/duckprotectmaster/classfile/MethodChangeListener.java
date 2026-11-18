package com.eltavine.duckprotectmaster.classfile;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.util.ObservableModel;

import java.io.IOException;

public interface MethodChangeListener extends ConstantPoolSource {
    void handleObservedChange(ObservableModel observableModel1, Object object, Object object1, Object object2) throws DuckProtectException, IOException;
}
