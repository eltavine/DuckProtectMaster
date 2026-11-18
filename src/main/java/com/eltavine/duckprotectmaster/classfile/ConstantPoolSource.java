package com.eltavine.duckprotectmaster.classfile;

import com.eltavine.duckprotectmaster.classfile.constpool.ConstantPoolEntry;

public interface ConstantPoolSource {
    ConstantPoolEntry getConstantPoolEntry(int ba);
}
