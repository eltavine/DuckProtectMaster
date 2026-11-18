package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.proguard.ProGuardInputTranslator;
import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.util.Properties;
import javax.swing.SwingUtilities;

public class ProGuardTranslateThread extends Thread {
    public String translatedScript;
    public final ProGuardTranslateDialog translateDialog;
    public Runnable resultUpdater;

    public ProGuardTranslateThread(ProGuardTranslateDialog proGuardTranslateDialog) {
        this.translateDialog = proGuardTranslateDialog;
        this.resultUpdater = new ProGuardTranslateResultUpdater(this);
    }

    @Override
    public void run() {
        try {
            this.translatedScript = ProGuardInputTranslator.translateToDuckProtectScript(this.translateDialog.proGuardArea.getText(), (Properties) null);
            SwingUtilities.invokeLater(this.resultUpdater);
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }
}
