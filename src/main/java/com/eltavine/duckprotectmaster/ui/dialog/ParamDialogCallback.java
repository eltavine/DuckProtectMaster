package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class ParamDialogCallback extends CallbackAdapter {
    public final ParameterListDialog parameterListDialog;

    public void onParameterEdited(String string) throws DuckProtectException, IOException {
        this.parameterListDialog.updateEditedParameter(string);
        this.parameterListDialog.onParametersChanged();
        this.parameterListDialog.toFront();
    }

    @Override
    public void onDialogResult(Object object) throws DuckProtectException, IOException {
        this.onParameterEdited((String) object);
    }

    public ParamDialogCallback(ParameterListDialog parameterListDialog1) {
        this.parameterListDialog = parameterListDialog1;
    }

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.parameterListDialog.toFront();
    }
}
