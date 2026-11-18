package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class ParameterAddCallback extends CallbackAdapter {
    public final ParameterListDialog parameterListDialog;

    @Override
    public void onDialogResult(Object object) throws DuckProtectException, IOException {
        this.onParameterTypeChosen((String) object);
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
    }

    public void onParameterTypeChosen(String string) throws DuckProtectException, IOException {
        ExclusionParamAddCallback exclusionParamAddCallback = new ExclusionParamAddCallback(this);
        ExclusionParamAddCallback exclusionParamAddCallback1 = exclusionParamAddCallback;
        this.parameterListDialog.openParameterEditor(string, (String) null, exclusionParamAddCallback1);
    }

    public ParameterAddCallback(ParameterListDialog parameterListDialog1) {
        this.parameterListDialog = parameterListDialog1;
    }
}
