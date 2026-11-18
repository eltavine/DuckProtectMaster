package com.eltavine.duckprotectmaster.classfile.attribute;

import com.eltavine.duckprotectmaster.classfile.constpool.UsedConstantsCollector;
import com.eltavine.duckprotectmaster.classfile.hierarchy.ClassResolver;
import com.eltavine.duckprotectmaster.config.IgnoreMissingReferencesSpec;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;

import java.io.IOException;
import java.util.Set;

public interface ReferencingAttribute {
    void resolveReferences(ClassResolver classResolver1, IgnoreMissingReferencesSpec ignoreMissingReferencesSpec1, ScriptEnvironment scriptEnvironment1) throws DuckProtectException, IOException;

    void applyMethodRenames();

    void collectReferencedClasses(Set set1);

    void applyFieldRenames();

    void collectReferencedMembers(Set set1, Set set2, Set set3, Set set4);

    void collectUsedConstants(char ba, int bb, UsedConstantsCollector usedConstantsCollector, char bc);

    String getOwnerName();

    boolean trimAnnotations(Object object, Object object1, Object object2);
}
