package com.eltavine.duckprotectmaster.ui.component;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.util.ObservableModel;

import java.io.IOException;
import javax.swing.SwingUtilities;

public class EdtCallbackInvoker {
    public EdtCallbackInvoker(EdtCallback edtCallback, ObservableModel observableModel1, Object object, Object object1, Object object2) throws DuckProtectException, IOException {
        if (SwingUtilities.isEventDispatchThread()) {
            this.invokeCallback(edtCallback, observableModel1, object, object1, object2);
        } else {
            SwingUtilities.invokeLater(new ChangeNotifyTask(this, edtCallback, observableModel1, object, object1, object2));
        }
    }

    public final void invokeCallback(EdtCallback edtCallback, ObservableModel observableModel1, Object object, Object object1, Object object2) throws DuckProtectException, IOException {
        edtCallback.handleChangeOnEdt(observableModel1, object, object1, object2);
    }
}
