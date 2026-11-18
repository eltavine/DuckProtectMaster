package com.eltavine.duckprotectmaster.classfile.hierarchy;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.parser.ast.ASTComplexAnnotationSpecifier;

import java.io.IOException;
import java.util.Set;

public interface ClassHierarchyQuery {
    ClassResolver getClassResolver();

    boolean implementsInterfaceByOriginalName(String string, String string1) throws DuckProtectException, IOException;

    boolean isHierarchySealed();

    String getOriginalClassName(Object object);

    boolean hasOriginalNameCaches();

    boolean isSubclassByOriginalName(String string, String string1) throws DuckProtectException, IOException;

    Set getClassAnnotations(String string, Integer integer, boolean bl) throws DuckProtectException, IOException;

    boolean extendsAnnotatedClass(String string, String string1, ASTComplexAnnotationSpecifier aSTComplexAnnotationSpecifier) throws DuckProtectException, IOException;

    Set getClassAnnotations(Object object, String string, Integer integer, boolean bl) throws DuckProtectException, IOException;

    boolean isSubclass(String string, String string1) throws DuckProtectException, IOException;

    boolean isObjectMethodSignature(Object object);

    boolean implementsAnnotatedInterface(String string, String string1, ASTComplexAnnotationSpecifier aSTComplexAnnotationSpecifier) throws DuckProtectException, IOException;

    boolean implementsAnnotatedInterfaceByOriginalName(String string, String string1, ASTComplexAnnotationSpecifier aSTComplexAnnotationSpecifier) throws DuckProtectException, IOException;

    boolean implementsInterface(String string, String string1) throws DuckProtectException, IOException;

    boolean extendsAnnotatedClassByOriginalName(String string, String string1, ASTComplexAnnotationSpecifier aSTComplexAnnotationSpecifier) throws DuckProtectException, IOException;

    boolean isHierarchyMarked();
}
