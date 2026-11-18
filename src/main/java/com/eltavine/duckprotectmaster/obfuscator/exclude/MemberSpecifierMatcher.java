package com.eltavine.duckprotectmaster.obfuscator.exclude;

import com.eltavine.duckprotectmaster.classfile.ClassFileBase;
import com.eltavine.duckprotectmaster.classfile.hierarchy.ClassHierarchyQuery;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public interface MemberSpecifierMatcher extends DescribableSpec {
    boolean hasMatchingMember(ClassFileBase classFileBase, ClassHierarchyQuery classHierarchyQuery) throws DuckProtectException, IOException;
}
