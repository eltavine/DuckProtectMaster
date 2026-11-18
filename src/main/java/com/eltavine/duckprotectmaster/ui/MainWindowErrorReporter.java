package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.ui.dialog.EscapeClosableFrame;

import java.io.IOException;

public class MainWindowErrorReporter extends GuiMessageReporter {
    public final DuckProtectMainWindow mainWindow;

    @Override
    public void reportErrorWithDetail(Object object, String string, String string1) throws DuckProtectException, IOException {
        String string2 = (String) object;
        super.reportErrorWithDetail(string2, string, string1);
        String string3 = string2 + this.getSeparatorFor(string2) + string;
        DuckProtectMainWindow.getLogWriter(this.mainWindow).println(string3);
        DuckProtectMainWindow.getLogWriter(this.mainWindow).println(string1);
        DuckProtectMainWindow.getLogWriter(this.mainWindow).flush();
        this.mainWindow.closeFrame();
    }

    public MainWindowErrorReporter(DuckProtectMainWindow duckprotectMainWindow, EscapeClosableFrame escapeClosableFrame, ScriptEnvironment scriptEnvironment1) {
        super(escapeClosableFrame, scriptEnvironment1);
        this.mainWindow = duckprotectMainWindow;
    }

    @Override
    public void reportError(Object object, String string) throws DuckProtectException, IOException {
        String string1 = (String) object;
        super.reportError(string1, string);
        String string2 = string1 + this.getSeparatorFor(string1) + string;
        DuckProtectMainWindow.getLogWriter(this.mainWindow).println(string2);
        DuckProtectMainWindow.getLogWriter(this.mainWindow).flush();
        this.mainWindow.closeFrame();
    }
}
