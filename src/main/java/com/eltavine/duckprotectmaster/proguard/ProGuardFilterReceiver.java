package com.eltavine.duckprotectmaster.proguard;

public interface ProGuardFilterReceiver {
    boolean addArchiveFilter(Object object);

    boolean addFileFilter(Object object);
}
