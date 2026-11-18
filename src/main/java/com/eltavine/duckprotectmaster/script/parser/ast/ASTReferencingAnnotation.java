package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.TypeTextHolder;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class ASTReferencingAnnotation extends DuckProtectScriptSimpleNode implements TypeTextHolder {
    public String annotationTypeName;

    @Override
    public void setTypeText(Object object) {
        this.annotationTypeName = (String) object;
    }

    public ASTReferencingAnnotation() {
        super(179);
    }

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object1;
        this.jjtGetNumChildren();
        this.jjtGetChild(0).execute(this, scriptEnvironment1);
        ASTRenameFilterParameter aSTRenameFilterParameter = (ASTRenameFilterParameter) object;
        if (this.annotationTypeName != null) {
            aSTRenameFilterParameter.setReferencingAnnotation(this.annotationTypeName);
        }
    }
}
