package com.eltavine.duckprotectmaster.classfile.attribute;

import com.eltavine.duckprotectmaster.classfile.ClassFileComponent;
import com.eltavine.duckprotectmaster.classfile.constpool.UsedConstantsCollector;
import com.eltavine.duckprotectmaster.classfile.insn.InstructionUsageFlag;
import com.eltavine.duckprotectmaster.classfile.insn.LabelInstruction;
import com.eltavine.duckprotectmaster.classfile.insn.LabelTargetHolder;
import com.eltavine.duckprotectmaster.util.SetMultiMap;

public abstract class StackMapFrame extends ClassFileComponent implements LabelTargetHolder {
    public int offset;
    public LabelInstruction label;
    public boolean valid = true;

    public LabelInstruction getLabel() {
        return this.label;
    }

    @Override
    public abstract void collectUsedConstants(char ba, int bb, UsedConstantsCollector usedConstantsCollector, char bc);

    @Override
    public void registerLabelTargets(SetMultiMap setMultiMap) {
        setMultiMap.addValue(this.label, this);
    }

    public abstract int getFrameSize();

    @Override
    public final void bindLabel(Integer integer, LabelInstruction labelInstruction) {
        this.label = labelInstruction;
    }

    public StackMapFrame(ClassFileComponent classFileComponent) {
        super(classFileComponent);
    }

    public final boolean isValid() {
        return this.valid;
    }

    @Override
    public InstructionUsageFlag getUsageFlag() {
        return InstructionUsageFlag.SET_USAGE_STACK_MAP;
    }
}
