package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DelegatingActionListener implements ActionListener {
    public PropertyEditListener editListener;

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        try {
            this.editListener.onEditAction(actionEvent);
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    public DelegatingActionListener(PropertyEditListener propertyEditListener) {
        this.editListener = propertyEditListener;
    }
}
