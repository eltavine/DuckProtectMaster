package com.eltavine.duckprotectmaster.util;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public interface ObservableModel {
    void notifyObservers(Object object, Object object1, Object object2) throws DuckProtectException, IOException;

    void notifyObserver(NodeVisitor nodeVisitor) throws DuckProtectException, IOException;

    void setChanged();

    void setChangedAndNotify() throws DuckProtectException, IOException;

    void addObserver(NodeVisitor nodeVisitor);

    void notifyObserverWithoutArgs(NodeVisitor nodeVisitor) throws DuckProtectException, IOException;

    void notifyObservers() throws DuckProtectException, IOException;

    void removeObserver(Object object);
}
