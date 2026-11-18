package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.classfile.ClassFileBase;
import com.eltavine.duckprotectmaster.classfile.hierarchy.ClassHierarchyQuery;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.obfuscator.exclude.MemberSpecifierMatcher;

import java.io.IOException;

public class ASTBracketedMemberSpecifier extends OrSpecifierNode implements MemberSpecifierMatcher {
    @Override
    public boolean hasMatchingMember(ClassFileBase classFileBase, ClassHierarchyQuery classHierarchyQuery) throws DuckProtectException, IOException {
        boolean bl = false;
        int ba = this.children.length;

        for (int i = 0; i < ba; i++) {
            if (((MemberSpecifierMatcher) this.children[i]).hasMatchingMember(classFileBase, classHierarchyQuery)) {
                bl = true;
                break;
            }
        }

        return super.negated ^ bl;
    }

    public ASTBracketedMemberSpecifier() {
        super(150);
    }
}
