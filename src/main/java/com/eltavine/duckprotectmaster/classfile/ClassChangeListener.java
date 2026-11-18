package com.eltavine.duckprotectmaster.classfile;

import com.eltavine.duckprotectmaster.classfile.constpool.ConstantPoolEntry;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.util.ObservableModel;

import java.io.IOException;

public interface ClassChangeListener {
    ConstantPoolEntry getConstantPoolEntry(int ba);

    void handleObservedChange(ObservableModel observableModel1, Object object, Object object1, Object object2) throws DuckProtectException, IOException;
}
