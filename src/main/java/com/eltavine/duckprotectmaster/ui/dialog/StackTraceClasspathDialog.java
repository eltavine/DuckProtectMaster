package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.GuiResources;
import com.eltavine.duckprotectmaster.UserPreferences;
import com.eltavine.duckprotectmaster.classfile.hierarchy.DuckProtectClasspath;
import com.eltavine.duckprotectmaster.util.DialogCallback;

import javax.swing.JFrame;

public class StackTraceClasspathDialog extends ClasspathDialog {
    private static final String HELP_PAGE_ID = "038";

    @Override
    public void saveClasspathPreference(String string) {
        super.userPreferences.setBytecodeClasspath(string);
        super.userPreferences.savePreferences();
    }

    @Override
    public void showHelp() {
        GuiResources.showHelpTopic(HELP_PAGE_ID);
    }

    public StackTraceClasspathDialog(
            JFrame jFrame, DuckProtectClasspath duckprotectClasspath, String string, String string1, UserPreferences userPreferences1, DialogCallback dialogCallback1
    ) {
        super(jFrame, "Obfuscated Bytecode Classpath", duckprotectClasspath, string, "OK", string1, userPreferences1, dialogCallback1);
    }
}
