package com.eltavine.duckprotectmaster.classfile.insn;

import com.eltavine.duckprotectmaster.classfile.constpool.ConstantPoolEntry;

public interface ConstantPoolOperand {
    ConstantPoolEntry getConstantPoolEntry();
}
