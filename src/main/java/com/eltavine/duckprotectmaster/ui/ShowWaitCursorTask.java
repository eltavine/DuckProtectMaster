package com.eltavine.duckprotectmaster.ui;

public class ShowWaitCursorTask implements Runnable {
    public final DuckProtectMainWindow mainWindow;

    @Override
    public void run() {
        DuckProtectMainWindow.applyWaitCursorOn(this.mainWindow);
    }

    public ShowWaitCursorTask(DuckProtectMainWindow duckprotectMainWindow) {
        this.mainWindow = duckprotectMainWindow;
    }
}
