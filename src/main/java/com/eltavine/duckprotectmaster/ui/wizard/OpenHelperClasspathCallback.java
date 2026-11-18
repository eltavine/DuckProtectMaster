package com.eltavine.duckprotectmaster.ui.wizard;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class OpenHelperClasspathCallback extends CallbackAdapter {
    public final OpenDialogHelper openHelper;

    public OpenHelperClasspathCallback(OpenDialogHelper openDialogHelper) {
        this.openHelper = openDialogHelper;
    }

    public void onClasspathResult(Integer integer) {
        OpenDialogHelper.accessOnClasspathResult(this.openHelper, integer);
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.openHelper.finishHelper();
    }

    @Override
    public void onDialogResult_v(Object object1, Object object) throws DuckProtectException, IOException {
        Integer integer = (Integer) object;
        this.onClasspathResult(integer);
    }
}
