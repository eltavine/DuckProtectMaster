package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.classfile.hierarchy.ClassRepository;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.log.MessageReporter;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.util.DialogCallback;

import java.io.File;
import java.io.IOException;

public class ASTSaveAllStatement extends SaveStatementNode {
    private static final String STATEMENT_NAME = "saveAll";

    @Override
    public String getStatementName() {
        return STATEMENT_NAME;
    }

    @Override
    public void saveClasses(
            ClassRepository classRepository1, File file1, MessageReporter messageReporter1, ScriptEnvironment scriptEnvironment1, DialogCallback dialogCallback1
    ) throws DuckProtectException, IOException {
        classRepository1.saveAll(
                this.getArchiveCompression(),
                this.isDeleteEmptyDirectories(),
                this.isDeleteXmlComments(),
                this.getLastModifiedTime(),
                file1,
                messageReporter1,
                scriptEnvironment1,
                dialogCallback1
        );
    }
}
