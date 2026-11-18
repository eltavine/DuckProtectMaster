package com.eltavine.duckprotectmaster.log;

import com.eltavine.duckprotectmaster.DuckProtectMaster;
import com.eltavine.duckprotectmaster.archive.InputFileLocation;
import com.eltavine.duckprotectmaster.archive.SourceArchive;
import com.eltavine.duckprotectmaster.classfile.hierarchy.ClassRepository;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.ui.OperationStatusCallback;
import com.eltavine.duckprotectmaster.util.MutableInt;
import com.eltavine.duckprotectmaster.util.NoOpCallback;
import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Set;

public class LoadLogWriterTask implements Runnable {
    public final DuckProtectMaster application;
    public final ConsoleMessageReporter messageReporter;
    public final ClassRepository classRepository;
    public final NoOpCallback callback;
    public final PrintWriter logWriter;

    @Override
    public void run() {
        try {
            DedupPrintWriter dedupPrintWriter = null;

            try {
                FileWriter fileWriter = new FileWriter("DuckProtect_LoadLog.txt");
                dedupPrintWriter = new DedupPrintWriter(fileWriter);
            } catch (IOException iOException1) {
                this.messageReporter.reportError("ERROR:", "Couldn't open DuckProtect_LoadLog.txt : " + iOException1.getClass().getName());
            }

            PrintWriter printWriter = null;

            try {
                printWriter = new PrintWriter(new FileWriter("DuckProtect_WarningLog.txt"), true);
            } catch (IOException iOException) {
                this.messageReporter.reportError("ERROR:", "Couldn't open DuckProtect_WarningLog.txt : " + iOException.getClass().getName());
            }

            ClassRepository classRepository1 = this.classRepository;
            InputFileLocation[] inputFileLocations4 = new InputFileLocation[0];
            SourceArchive[] sourceArchives1 = new SourceArchive[0];
            String string1 = (String) null;
            InputFileLocation[] inputFileLocations5 = new InputFileLocation[0];
            InputFileLocation[] inputFileLocations6 = new InputFileLocation[0];
            InputFileLocation[] inputFileLocations7 = new InputFileLocation[0];
            InputFileLocation[] inputFileLocations8 = new InputFileLocation[0];
            ConsoleMessageReporter consoleMessageReporter1 = this.messageReporter;
            NoOpCallback noOpCallback1 = this.callback;
            ScriptEnvironment scriptEnvironment2 = (ScriptEnvironment) null;
            MutableInt mutableInt1 = new MutableInt(0);
            PrintWriter printWriter2 = this.logWriter;
            MutableInt mutableInt = mutableInt1;
            PrintWriter printWriter1 = printWriter;
            DedupPrintWriter dedupPrintWriter1 = dedupPrintWriter;
            ScriptEnvironment scriptEnvironment1 = scriptEnvironment2;
            Object object5 = null;
            NoOpCallback noOpCallback = noOpCallback1;
            ConsoleMessageReporter consoleMessageReporter = consoleMessageReporter1;
            Boolean boolean1 = true;
            InputFileLocation[] inputFileLocations3 = inputFileLocations8;
            InputFileLocation[] inputFileLocations2 = inputFileLocations7;
            InputFileLocation[] inputFileLocations1 = inputFileLocations6;
            InputFileLocation[] inputFileLocations = inputFileLocations5;
            String string = string1;
            Object object4 = null;
            Object object3 = null;
            Object object2 = null;
            Object object1 = null;
            Object object = null;
            classRepository1.openClasses(
                    inputFileLocations4,
                    sourceArchives1,
                    (Set) null,
                    (Set) object,
                    (Set) object1,
                    (Set) object2,
                    (Set) object3,
                    (Set) object4,
                    string,
                    inputFileLocations,
                    inputFileLocations1,
                    inputFileLocations2,
                    inputFileLocations3,
                    boolean1,
                    consoleMessageReporter,
                    noOpCallback,
                    (OperationStatusCallback) object5,
                    scriptEnvironment1,
                    dedupPrintWriter1,
                    printWriter1,
                    mutableInt,
                    printWriter2
            );
            if (dedupPrintWriter != null) {
                dedupPrintWriter.close();
            }

            if (printWriter != null) {
                printWriter.close();
            }
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    public LoadLogWriterTask(
            DuckProtectMaster duckProtectMaster,
            ConsoleMessageReporter consoleMessageReporter,
            ClassRepository classRepository1,
            NoOpCallback noOpCallback,
            PrintWriter printWriter
    ) {
        this.application = duckProtectMaster;
        this.messageReporter = consoleMessageReporter;
        this.classRepository = classRepository1;
        this.callback = noOpCallback;
        this.logWriter = printWriter;
    }
}
