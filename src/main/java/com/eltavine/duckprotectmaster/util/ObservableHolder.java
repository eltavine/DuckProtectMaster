package com.eltavine.duckprotectmaster.util;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class ObservableHolder extends ChangeObservable {
    public Object value;

    public ObservableHolder(Object object) throws DuckProtectException, IOException {
        this.setValue(object);
    }

    public Object getValue() {
        return this.value;
    }

    public boolean isValueNull() {
        return this.value == null;
    }

    public void setValue(Object object) throws DuckProtectException, IOException {
        this.value = object;
        this.setChanged();
        this.notifyObservers(object, null, null);
    }

    public ObservableHolder() throws DuckProtectException, IOException {
        this.setValue(null);
    }

    public ObservableHolder clearValue() throws DuckProtectException, IOException {
        this.setValue(null);
        return this;
    }
}
