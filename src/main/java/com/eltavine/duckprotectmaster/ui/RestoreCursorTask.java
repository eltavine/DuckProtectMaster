package com.eltavine.duckprotectmaster.ui;

public class RestoreCursorTask implements Runnable {
    public final DuckProtectMainWindow mainWindow;

    public RestoreCursorTask(DuckProtectMainWindow duckprotectMainWindow) {
        this.mainWindow = duckprotectMainWindow;
    }

    @Override
    public void run() {
        this.mainWindow.applyDefaultCursor();
    }
}
