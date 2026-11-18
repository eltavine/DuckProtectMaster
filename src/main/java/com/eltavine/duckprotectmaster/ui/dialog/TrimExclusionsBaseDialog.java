package com.eltavine.duckprotectmaster.ui.dialog;

import com.eltavine.duckprotectmaster.classfile.hierarchy.ClassRepository;
import com.eltavine.duckprotectmaster.config.TrimExcludeSettings;
import com.eltavine.duckprotectmaster.config.TrimOptions;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectProcessingException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.parser.ast.ASTTrimExcludeStatement;
import com.eltavine.duckprotectmaster.script.parser.ast.ParameterListStatement;
import com.eltavine.duckprotectmaster.ui.GuiMessageReporter;
import com.eltavine.duckprotectmaster.ui.DuckProtectMainWindow;
import com.eltavine.duckprotectmaster.util.DialogCallback;

import java.io.IOException;
import java.util.List;
import java.util.Vector;
import javax.swing.JButton;

public abstract class TrimExclusionsBaseDialog extends TrimExclusionsDialogBase {
    public JButton testBtn;

    public TrimExclusionsBaseDialog(
            String string,
            DuckProtectMainWindow duckprotectMainWindow,
            List list1,
            TrimExcludeSettings trimExcludeSettings1,
            ClassRepository classRepository1,
            TrimOptions trimOptions1,
            ScriptEnvironment scriptEnvironment1,
            DialogCallback dialogCallback1
    ) throws DuckProtectException, IOException {
        super(string, duckprotectMainWindow, list1, trimExcludeSettings1, classRepository1, trimOptions1, scriptEnvironment1, dialogCallback1);
    }

    public final void runTestTrim() throws DuckProtectException, IOException {
        this.saveParameters();
        List list1 = super.wizardSettings.getEntryList();
        if (super.classRepository.hasNoClassesOpened()) {
            new MessageBoxDialog(this, "No classes opened", "The are no classes opened. Use the \"File | Open\" menu on the Browser window.");
        } else if (!super.classRepository.hasProgramClasses()) {
            new MessageBoxDialog(
                    this,
                    "Only module-info.class files opened",
                    "The are no classes other than module-info opened. Use the \"File | Open\" menu on the Browser window."
            );
        } else {
            Vector vector = new Vector(1);
            String string = ASTTrimExcludeStatement.formatTrimExcludeStatement(list1, 12);
            if (string != null) {
                ParameterListStatement parameterListStatement;
                try {
                    parameterListStatement = ASTTrimExcludeStatement.parseDefaultTrimExclude(string, super.scriptEnvironment);
                } catch (DuckProtectProcessingException duckprotectProcessingException) {
                    super.scriptEnvironment.logWarning(duckprotectProcessingException.getMessage());
                    new MessageBoxDialog(this, "Error", "Unexpected error in exclude parameters. (3) See the log for more detail.");
                    return;
                }

                vector.addElement(parameterListStatement);
            }

            GuiMessageReporter guiMessageReporter = new GuiMessageReporter(this, super.scriptEnvironment);
            ExclusionDialogCallback exclusionDialogCallback = new ExclusionDialogCallback(this);
            TestTrimReportTask testTrimReportTask = new TestTrimReportTask(this, vector, guiMessageReporter, exclusionDialogCallback);
            this.showWaitCursor();
            new Thread(testTrimReportTask).start();
        }
    }

    static {
        try {
            staticInit();
        } catch (Exception exception) {
            throw new ExceptionInInitializerError(exception);
        }
    }

    private static void staticInit() {
    }
}
