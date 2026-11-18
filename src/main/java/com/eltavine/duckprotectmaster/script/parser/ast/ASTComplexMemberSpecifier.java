package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.classfile.ClassFileBase;
import com.eltavine.duckprotectmaster.classfile.hierarchy.ClassHierarchyQuery;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.obfuscator.exclude.MemberSpecifierMatcher;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public class ASTComplexMemberSpecifier extends DuckProtectScriptSimpleNode implements MemberSpecifierMatcher {
    @Override
    public final boolean hasMatchingMember(ClassFileBase classFileBase, ClassHierarchyQuery classHierarchyQuery) throws DuckProtectException, IOException {
        return ((MemberSpecifierMatcher) this.jjtGetChild(0)).hasMatchingMember(classFileBase, classHierarchyQuery);
    }

    public ASTComplexMemberSpecifier() {
        super(149);
    }

    @Override
    public void execute(Object object1, Object object) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object;
        this.jjtGetChild(0).execute(this, scriptEnvironment1);
    }

    @Override
    public String getSpecText() {
        new StringBuffer();
        return ((MemberSpecifierMatcher) this.jjtGetChild(0)).getSpecText();
    }
}
