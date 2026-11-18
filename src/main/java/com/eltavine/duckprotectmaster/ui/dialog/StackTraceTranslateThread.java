package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.changelog.StackTraceTranslateException;
import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import javax.swing.SwingUtilities;

public class StackTraceTranslateThread extends Thread {
    public String translatedTrace;
    public final StackTraceTranslateDialog translateDialog;
    public Runnable doneRunnable;

    @Override
    public void run() {
        try {
            Runnable runnable;
            label16:
            {
                try {
                    this.translatedTrace = this.translateDialog
                            .translator
                            .translate(this.translateDialog.traceArea.getText(), this.translateDialog.useBytecodeChk.isSelected());
                } catch (StackTraceTranslateException stackTraceTranslateException) {
                    this.translatedTrace = stackTraceTranslateException.getMessage();
                    runnable = this.doneRunnable;
                    break label16;
                }

                runnable = this.doneRunnable;
            }

            SwingUtilities.invokeLater(runnable);
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    public StackTraceTranslateThread(StackTraceTranslateDialog stackTraceTranslateDialog) {
        this.translateDialog = stackTraceTranslateDialog;
        this.doneRunnable = new TranslationDoneRunnable(this);
    }
}
