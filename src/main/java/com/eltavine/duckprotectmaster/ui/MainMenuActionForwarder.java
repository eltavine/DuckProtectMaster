package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainMenuActionForwarder implements ActionListener {
    public final DuckProtectMainWindow mainWindow;

    public MainMenuActionForwarder(DuckProtectMainWindow duckprotectMainWindow) {
        this.mainWindow = duckprotectMainWindow;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        try {
            this.mainWindow.handleMenuAction(actionEvent);
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }
}
