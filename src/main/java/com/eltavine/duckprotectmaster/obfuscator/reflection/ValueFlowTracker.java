package com.eltavine.duckprotectmaster.obfuscator.reflection;

import com.eltavine.duckprotectmaster.classfile.insn.BasicBlock;
import com.eltavine.duckprotectmaster.classfile.insn.MethodFlowAnalyzer;
import com.eltavine.duckprotectmaster.classfile.insn.ValueTraceFrame;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public interface ValueFlowTracker {
    void markVisited(int ba, int bb, int bc);

    boolean traceAtInstruction(ValueTraceFrame valueTraceFrame, int ba, BasicBlock basicBlock) throws DuckProtectException, IOException;

    ValueFlowTracker getTrackerFrom(MethodFlowAnalyzer methodFlowAnalyzer);

    boolean isVisited(int ba, int bb, int bc);
}
