package com.eltavine.duckprotectmaster.classfile.constpool;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public interface LoadableConstant extends ConstantReferenceVisitable {
    void setValueFromString(String string) throws DuckProtectException, IOException;

    @Override
    boolean registerUsage(UsedConstantsCollector usedConstantsCollector, Object object, Object object1);

    String getEditableValue();

    String getTypeName();
}
