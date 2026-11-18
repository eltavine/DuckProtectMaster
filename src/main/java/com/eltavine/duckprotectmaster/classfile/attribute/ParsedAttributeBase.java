package com.eltavine.duckprotectmaster.classfile.attribute;

import com.eltavine.duckprotectmaster.classfile.ClassFileComponent;
import com.eltavine.duckprotectmaster.classfile.ClassFileInputStream;
import com.eltavine.duckprotectmaster.classfile.constpool.ConstantUtf8;
import com.eltavine.duckprotectmaster.util.ListMultimap;

import java.io.IOException;

public abstract class ParsedAttributeBase extends Attribute {
    public byte[] rawBytes;
    public boolean valid = true;

    public ParsedAttributeBase(ClassFileComponent classFileComponent, ConstantUtf8 constantUtf8) {
        super(classFileComponent, constantUtf8, 2);
    }

    public final boolean isValid() {
        return this.valid;
    }

    public ParsedAttributeBase(
            ClassFileComponent classFileComponent, int ba, String string, ClassFileInputStream classFileInputStream, ListMultimap listMultimap
    ) throws IOException {
        super(classFileComponent, ba, string, classFileInputStream, listMultimap);
    }
}
