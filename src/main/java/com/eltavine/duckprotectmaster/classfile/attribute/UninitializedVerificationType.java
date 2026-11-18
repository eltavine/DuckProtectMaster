package com.eltavine.duckprotectmaster.classfile.attribute;

import com.eltavine.duckprotectmaster.classfile.ClassFileComponent;
import com.eltavine.duckprotectmaster.classfile.ClassFileInputStream;
import com.eltavine.duckprotectmaster.classfile.insn.InstructionUsageFlag;
import com.eltavine.duckprotectmaster.classfile.insn.LabelInstruction;
import com.eltavine.duckprotectmaster.classfile.insn.LabelTargetHolder;
import com.eltavine.duckprotectmaster.classfile.insn.TypeInstruction;
import com.eltavine.duckprotectmaster.util.ListMultimap;
import com.eltavine.duckprotectmaster.util.SetMultiMap;
import com.eltavine.duckprotectmaster.util.DuckProtectAssert;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Map;

public class UninitializedVerificationType extends VerificationTypeInfo implements LabelTargetHolder {
    public LabelInstruction offsetLabel;
    public TypeInstruction newInstruction;
    private static final String INVALID_ENTRY_MESSAGE = "Invalid StackMap Entry in ";

    @Override
    public void bindLabel(Integer integer, LabelInstruction labelInstruction) {
        this.offsetLabel = labelInstruction;
    }

    @Override
    public InstructionUsageFlag getUsageFlag() {
        return InstructionUsageFlag.SET_USAGE_STACK_MAP;
    }

    public UninitializedVerificationType(ClassFileComponent classFileComponent, int ba, ClassFileInputStream classFileInputStream, ListMultimap listMultimap) throws IOException {
        super(classFileComponent, ba);
        int bb = classFileInputStream.readUnsignedShort();
        listMultimap.addValue(integerCache.valueOf(bb), this);
    }

    @Override
    public boolean isSameType(VerificationTypeInfo verificationTypeInfo) {
        if (this.tag == verificationTypeInfo.tag) {
            UninitializedVerificationType uninitializedVerificationType1 = (UninitializedVerificationType) verificationTypeInfo;
            return this.newInstruction == uninitializedVerificationType1.newInstruction;
        } else {
            return false;
        }
    }

    @Override
    public void writeRemapped(DataOutputStream dataOutputStream, Map map1) throws IOException {
        if (!this.valid) {
            DuckProtectAssert.assertTrue(false, new String[]{INVALID_ENTRY_MESSAGE + this.getDottedClassName()});
        }

        dataOutputStream.writeByte(this.tag);
        if (this.offsetLabel != null) {
            dataOutputStream.writeShort(this.offsetLabel.getOffset());
        } else {
            dataOutputStream.writeShort(this.newInstruction.getBytecodeOffset());
        }
    }

    public UninitializedVerificationType(ClassFileComponent classFileComponent, TypeInstruction typeInstruction) {
        super(classFileComponent, 8);
        this.newInstruction = typeInstruction;
    }

    @Override
    public void registerLabelTargets(SetMultiMap setMultiMap) {
        if (this.offsetLabel != null) {
            setMultiMap.addValue(this.offsetLabel, this);
        }
    }
}
