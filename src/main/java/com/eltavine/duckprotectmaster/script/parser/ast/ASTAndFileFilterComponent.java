package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.FileFilterComponentSink;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class ASTAndFileFilterComponent extends DuckProtectScriptSimpleNode implements FileFilterComponentSink {
    @Override
    public void addFileFilterComponent(Object object) {
        FileFilterNodeBase fileFilterNodeBase = (FileFilterNodeBase) object;
        ((ASTFileFilter) this.jjtGetParent()).addAndTerm(fileFilterNodeBase);
    }

    @Override
    public void execute(Object object1, Object object) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object;
        this.jjtGetNumChildren();
        ((FileFilterNodeBase) this.jjtGetChild(0)).execute(this, scriptEnvironment1);
    }

    public ASTAndFileFilterComponent() {
        super(10);
    }
}
