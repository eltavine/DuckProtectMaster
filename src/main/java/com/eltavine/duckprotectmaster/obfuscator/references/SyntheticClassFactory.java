package com.eltavine.duckprotectmaster.obfuscator.references;

import com.eltavine.duckprotectmaster.classfile.ProgramClass;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

public interface SyntheticClassFactory {
    ProgramClass createSyntheticClass(String string, int ba, int bb, int bc, Object object) throws DuckProtectException;
}
