package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.TypeTextHolder;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptNode;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;
import java.util.ArrayList;

public class DuckProtectScriptASTImplementsClause extends DuckProtectScriptSimpleNode implements TypeTextHolder {
    public ArrayList interfaceNames = new ArrayList();

    @Override
    public void setTypeText(Object object) {
        this.interfaceNames.add(object);
    }

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object1;
        DuckProtectScriptNode duckprotectScriptNode = (DuckProtectScriptNode) object;
        int ba = this.jjtGetNumChildren();

        for (int i = 0; i < ba; i++) {
            this.jjtGetChild(i).execute(this, scriptEnvironment1);
        }

        ASTRenameFilterParameter aSTRenameFilterParameter = (ASTRenameFilterParameter) duckprotectScriptNode;
        int bc = 0;
        int be = 0;

        for (ArrayList arrayList = this.interfaceNames; be < arrayList.size(); arrayList = this.interfaceNames) {
            aSTRenameFilterParameter.addImplementsName((String) this.interfaceNames.get(bc));
            be = ++bc;
        }

        boolean bl = false;

        for (int i = 0; i < ba; i++) {
            DuckProtectScriptNode duckprotectScriptNode1 = this.jjtGetChild(i);
            if (duckprotectScriptNode1 instanceof ASTComplexAnnotationSpecifier) {
                aSTRenameFilterParameter.addImplementsAnnotation((ASTComplexAnnotationSpecifier) duckprotectScriptNode1);
                bl = true;
            } else if (duckprotectScriptNode1 instanceof ASTQualifiedClassName) {
                if (!bl) {
                    aSTRenameFilterParameter.addImplementsAnnotation(null);
                }

                bl = false;
            }
        }
    }

    public DuckProtectScriptASTImplementsClause() {
        super(154);
    }
}
