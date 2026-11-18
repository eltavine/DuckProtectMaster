package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class MainWindowCloseListener extends WindowAdapter {
    public final DuckProtectMainWindow mainWindow;

    public MainWindowCloseListener(DuckProtectMainWindow duckprotectMainWindow) {
        this.mainWindow = duckprotectMainWindow;
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        try {
            this.mainWindow.closeFrame();
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    @Override
    public void windowClosed(WindowEvent windowEvent) {
        System.gc();
    }
}
