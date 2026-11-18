package com.eltavine.duckprotectmaster.classfile.attribute;

import com.eltavine.duckprotectmaster.classfile.ClassFileComponent;
import com.eltavine.duckprotectmaster.classfile.ClassFileInputStream;
import com.eltavine.duckprotectmaster.classfile.constpool.ConstantUtf8;
import com.eltavine.duckprotectmaster.classfile.constpool.UsedConstantsCollector;
import com.eltavine.duckprotectmaster.util.ListMultimap;

import java.io.IOException;

public class SyntheticAttribute extends Attribute {
    public SyntheticAttribute(ClassFileComponent classFileComponent, int ba, String string, ClassFileInputStream classFileInputStream, ListMultimap listMultimap) throws IOException {
        super(classFileComponent, ba, string, classFileInputStream, listMultimap);
    }

    public SyntheticAttribute(ConstantUtf8 constantUtf8) {
        super(null, constantUtf8, 0);
    }

    @Override
    public void collectUsedConstants(char ba, int bb, UsedConstantsCollector usedConstantsCollector, char bc) {
        usedConstantsCollector.markUsed(this.nameConstant, this, this.getParent());
    }
}
