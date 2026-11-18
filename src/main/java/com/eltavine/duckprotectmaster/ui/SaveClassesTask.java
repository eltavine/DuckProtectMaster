package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.log.MessageReporter;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.util.DialogCallback;
import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.io.File;

public class SaveClassesTask implements Runnable {
    public final DuckProtectMainWindow mainWindow;
    public final File saveLocation;
    public final MessageReporter messageReporter;
    public final ScriptEnvironment scriptEnvironment;
    public final DialogCallback progressCallback;
    public final DialogCallback completionCallback;

    @Override
    public void run() {
        try {
            DuckProtectMainWindow.accessClassRepository(this.mainWindow)
                    .saveAll(1, false, false, (String) null, this.saveLocation, this.messageReporter, this.scriptEnvironment, this.progressCallback);
            if (this.completionCallback != null) {
                this.completionCallback.onDialogCancelled();
            }
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    public SaveClassesTask(
            DuckProtectMainWindow duckprotectMainWindow,
            File file1,
            MessageReporter messageReporter1,
            ScriptEnvironment scriptEnvironment1,
            DialogCallback dialogCallback1,
            DialogCallback dialogCallback2
    ) {
        this.mainWindow = duckprotectMainWindow;
        this.saveLocation = file1;
        this.messageReporter = messageReporter1;
        this.scriptEnvironment = scriptEnvironment1;
        this.progressCallback = dialogCallback1;
        this.completionCallback = dialogCallback2;
    }
}
