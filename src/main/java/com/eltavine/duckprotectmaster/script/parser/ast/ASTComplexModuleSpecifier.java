package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.obfuscator.exclude.QualifiedNameMatcher;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptNode;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;
import java.util.List;

public class ASTComplexModuleSpecifier extends NameMatchingSpecifierNode {
    public boolean excludesModuleName;

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        DuckProtectScriptNode duckprotectScriptNode = (DuckProtectScriptNode) object;
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object1;
        this.jjtGetChild(0).execute(this, scriptEnvironment1);
        if (duckprotectScriptNode instanceof ASTRenameFilterParameter) {
            ((ASTRenameFilterParameter) duckprotectScriptNode).setModuleSpecifier(this);
        }
    }

    @Override
    public String getSpecText() {
        int flowControlKey = DuckProtectScriptSimpleNode.getFlowControlKey();
        StringBuilder stringBuilder = new StringBuilder();
        String string = ((QualifiedNameMatcher) this.jjtGetChild(0)).getSpecText();
        if (flowControlKey != 0) {
            stringBuilder = stringBuilder.append(string);
            string = this.excludesModuleName ? "^" : "";
        }

        return stringBuilder.append(string).toString();
    }

    public void setExcludesModuleName() {
        this.excludesModuleName = true;
    }

    public double estimateMatchFraction() {
        double ba = 1.0;
        QualifiedNameMatcher qualifiedNameMatcher = (QualifiedNameMatcher) this.jjtGetChild(0);
        if (qualifiedNameMatcher instanceof ASTModuleName) {
            List list1 = ((ASTModuleName) qualifiedNameMatcher).getNameComponents();
            if (list1.size() > 0) {
                if (ASTRenameFilterParameter.isAnyWildcard((String) list1.get(list1.size() - 1))) {
                    if (list1.size() > 1) {
                        ba *= 0.25;
                    }
                } else {
                    ba *= 0.1;
                }
            }
        }

        return ba;
    }

    public ASTComplexModuleSpecifier() {
        super(182);
    }

    @Override
    public boolean isLiteralName() {
        QualifiedNameMatcher qualifiedNameMatcher = (QualifiedNameMatcher) this.jjtGetChild(0);
        return qualifiedNameMatcher instanceof NameMatchingSpecifierNode ? ((NameMatchingSpecifierNode) qualifiedNameMatcher).isLiteralName() : false;
    }
}
