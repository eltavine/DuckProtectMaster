package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.obfuscator.exclude.AnnotationMatcher;
import com.eltavine.duckprotectmaster.obfuscator.exclude.QualifiedNameMatcher;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptNode;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;
import com.eltavine.duckprotectmaster.util.DuckProtectStringUtils;

import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

public class ASTAnnotation extends DuckProtectScriptSimpleNode implements AnnotationMatcher {
    public String internalNamePattern;
    public String namePattern;

    public ASTAnnotation() {
        super(181);
    }

    @Override
    public String getSpecText() {
        return "@" + this.namePattern;
    }

    @Override
    public void execute(Object object1, Object object) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object;
        StringBuilder stringBuilder = new StringBuilder();
        int ba = this.jjtGetNumChildren();

        for (int i = 0; i < ba; i++) {
            DuckProtectScriptNode duckprotectScriptNode = this.jjtGetChild(i);
            duckprotectScriptNode.execute(this, scriptEnvironment1);
            QualifiedNameMatcher qualifiedNameMatcher = (QualifiedNameMatcher) duckprotectScriptNode;
            stringBuilder.append(qualifiedNameMatcher.getSpecText());
        }

        this.namePattern = stringBuilder.toString();
        this.internalNamePattern = this.namePattern.replace('.', '/');
    }

    public boolean isLiteralName() {
        return this.internalNamePattern.indexOf("*") == -1;
    }

    @Override
    public boolean matchesAnyAnnotation(Set set1) {
        Iterator iterator = set1.iterator();

        while (iterator.hasNext()) {
            if (DuckProtectStringUtils.matchesWildcard((String) iterator.next(), this.internalNamePattern)) {
                return true;
            }
        }

        return false;
    }
}
