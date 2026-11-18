package com.eltavine.duckprotectmaster.classfile.hierarchy;

import com.eltavine.duckprotectmaster.classfile.ClassFileBase;
import com.eltavine.duckprotectmaster.classfile.NamedTypeRef;
import com.eltavine.duckprotectmaster.config.IgnoreMissingReferencesSpec;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public class ArrayTypeReference implements NamedTypeRef {
    private static final String LOOKUP_REASON = "looking for array type";
    public final String arrayDescriptor;
    public final int dimensions;
    public ClassFileBase elementClass;

    @Override
    public String getClassName() {
        return this.elementClass == null
                ? this.arrayDescriptor
                : ClassFileBase.toTypeDescriptor(this.elementClass.getClassName(), this.dimensions).replace('/', '.');
    }

    public ArrayTypeReference(String string, Integer integer, ClassResolver classResolver1, IgnoreMissingReferencesSpec ignoreMissingReferencesSpec1) throws DuckProtectException, IOException {
        this.arrayDescriptor = string;
        this.dimensions = string.lastIndexOf("[") + 1;
        String string1 = ClassFileBase.extractClassName(this.arrayDescriptor);
        if (string1 != null) {
            this.elementClass = classResolver1.getVersionedClass(string1, integer, LOOKUP_REASON, ignoreMissingReferencesSpec1);
        }
    }

    @Override
    public boolean isPrimitive() {
        return false;
    }
}
