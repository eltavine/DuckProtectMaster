package com.eltavine.duckprotectmaster.classfile.constpool;

import com.eltavine.duckprotectmaster.exceptions.ClassFileFormatException;
import com.eltavine.duckprotectmaster.util.ListMultimap;

public interface ResolvableConstant {
    int getIndex();

    ConstantPoolEntry resolve(ListMultimap listMultimap, ListMultimap listMultimap1, ListMultimap listMultimap2, ListMultimap listMultimap3) throws ClassFileFormatException;
}
