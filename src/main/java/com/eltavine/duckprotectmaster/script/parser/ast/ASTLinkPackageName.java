package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class ASTLinkPackageName extends DuckProtectScriptSimpleNode {
    public ASTLinkPackageName() {
        super(193);
    }

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        ASTRenameFilterParameter aSTRenameFilterParameter = (ASTRenameFilterParameter) object;
        int ba = this.jjtGetNumChildren();
        StringBuffer stringBuffer = new StringBuffer();

        for (int i = 0; i < ba; i++) {
            stringBuffer.append(((ScriptValueNode) this.jjtGetChild(i)).getValue());
            if (i < ba - 1) {
                stringBuffer.append("/");
            }
        }

        aSTRenameFilterParameter.addLinkPackageName(stringBuffer.toString());
    }
}
