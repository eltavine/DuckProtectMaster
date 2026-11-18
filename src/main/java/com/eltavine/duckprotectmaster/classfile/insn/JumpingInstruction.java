package com.eltavine.duckprotectmaster.classfile.insn;

import com.eltavine.duckprotectmaster.util.ListMultimap;

import java.util.List;
import java.util.Map;

public interface JumpingInstruction extends LabelTargetHolder {
    void addSuccessorBlocks(Map map1, ListMultimap listMultimap, List list1);
}
