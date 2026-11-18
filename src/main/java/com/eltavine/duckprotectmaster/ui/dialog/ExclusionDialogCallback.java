package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.CallbackAdapter;

import java.io.IOException;

public class ExclusionDialogCallback extends CallbackAdapter {
    public final TrimExclusionsBaseDialog dialog;

    @Override
    public void onDialogCancelled() throws DuckProtectException, IOException {
        this.dialog.showDefaultCursor();
    }

    public ExclusionDialogCallback(TrimExclusionsBaseDialog trimExclusionsBaseDialog) {
        this.dialog = trimExclusionsBaseDialog;
    }
}
