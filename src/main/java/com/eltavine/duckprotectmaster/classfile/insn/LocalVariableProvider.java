package com.eltavine.duckprotectmaster.classfile.insn;

public interface LocalVariableProvider {
    LocalVariableSlot lookupSlot(int ba, LocalVariableAccessKind localVariableAccessKind, int bb);
}
