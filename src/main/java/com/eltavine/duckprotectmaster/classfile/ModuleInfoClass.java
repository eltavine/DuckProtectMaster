package com.eltavine.duckprotectmaster.classfile;

import com.eltavine.duckprotectmaster.archive.InputFileLocation;
import com.eltavine.duckprotectmaster.classfile.attribute.Attribute;
import com.eltavine.duckprotectmaster.classfile.attribute.ModuleAttribute;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.util.ListenerRegistry;
import com.eltavine.duckprotectmaster.util.ObservableHolder;
import com.eltavine.duckprotectmaster.util.ThreeKeyMultiMap;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;

public class ModuleInfoClass extends ProgramClass {
    public ModuleAttribute moduleAttribute;
    public String moduleName;
    private final String originalModuleName;

    public ModuleInfoClass(
            ClassFileInputStream classFileInputStream,
            InputFileLocation inputFileLocation,
            ObservableHolder observableHolder,
            ListenerRegistry listenerRegistry1,
            PrintWriter printWriter,
            ThreeKeyMultiMap threeKeyMultiMap
    ) throws DuckProtectException, IOException {
        super(classFileInputStream, inputFileLocation, observableHolder, listenerRegistry1, printWriter, threeKeyMultiMap);

        for (Attribute attribute : this.attributes) {
            if (attribute instanceof ModuleAttribute) {
                this.moduleAttribute = (ModuleAttribute) attribute;
                break;
            }
        }

        this.moduleName = this.moduleAttribute.getModuleName();
        this.originalModuleName = this.moduleName;
    }

    public void applyPackageRenames(HashMap hashMap) {
        this.constantPool.applyPackageRenames(hashMap);
    }

    public String getModuleName() {
        return this.moduleName;
    }
}
