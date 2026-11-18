package com.eltavine.duckprotectmaster.obfuscator.exclude;

import com.eltavine.duckprotectmaster.classfile.ProgramClass;
import com.eltavine.duckprotectmaster.classfile.hierarchy.ClassRepository;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;

import java.io.IOException;
import java.util.List;

public abstract class ExclusionHandlerBase extends ExclusionSetBase {
    public List unexclusionStatements;

    public abstract void unexcludeClass(ProgramClass programClass1, String string) throws DuckProtectException, IOException;

    public ExclusionHandlerBase(ClassRepository classRepository1, List list1, List list2, ScriptEnvironment scriptEnvironment1) {
        super(classRepository1, list1, scriptEnvironment1);
        this.unexclusionStatements = list2;
    }
}
