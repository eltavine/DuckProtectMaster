package com.eltavine.duckprotectmaster.classfile.attribute;

import com.eltavine.duckprotectmaster.classfile.ClassFileBase;
import com.eltavine.duckprotectmaster.classfile.ClassFileComponent;
import com.eltavine.duckprotectmaster.classfile.ClassFileInputStream;
import com.eltavine.duckprotectmaster.classfile.MemberInfo;
import com.eltavine.duckprotectmaster.classfile.MethodInfo;
import com.eltavine.duckprotectmaster.util.ListMultimap;

import java.io.IOException;

public abstract class AnnotationAttributeBase extends ParsedAttributeBase implements ReferencingAttribute {
    @Override
    public String getOwnerName() {
        ClassFileComponent classFileComponent = this.getParent();
        if (classFileComponent instanceof ClassFileBase) {
            return ((ClassFileBase) classFileComponent).getLocationName();
        } else if (classFileComponent instanceof MemberInfo) {
            return ((MemberInfo) classFileComponent).toDisplayString();
        } else if (classFileComponent instanceof CodeAttributeBody) {
            return ((MethodInfo) ((CodeAttributeBody) classFileComponent).getParent()).toDisplayString();
        } else {
            return classFileComponent instanceof RecordComponent ? ((RecordAttribute) ((RecordComponent) classFileComponent).getParent()).getLocationName() : "";
        }
    }

    public AnnotationAttributeBase(
            ClassFileComponent classFileComponent, int ba, String string, ClassFileInputStream classFileInputStream, ListMultimap listMultimap
    ) throws IOException {
        super(classFileComponent, ba, string, classFileInputStream, listMultimap);
    }

    public boolean isClassLevel() {
        return this.getParent() instanceof ClassFileBase;
    }
}
