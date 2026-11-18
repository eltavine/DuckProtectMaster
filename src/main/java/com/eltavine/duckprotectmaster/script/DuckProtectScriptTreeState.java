package com.eltavine.duckprotectmaster.script;

import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptNode;

import java.util.ArrayList;
import java.util.List;

public class DuckProtectScriptTreeState {
    public boolean nodeCreated;
    public List nodes = new ArrayList();
    public List marks = new ArrayList();
    public int stackSize = 0;
    public int currentMark = 0;

    public void closeNodeScope(DuckProtectScriptNode duckprotectScriptNode) {
        int ba = this.nodeArity();
        this.currentMark = (Integer) this.marks.remove(this.marks.size() - 1);

        while (true) {
            int bb = ba;
            ba += -1;
            if (bb <= 0) {
                duckprotectScriptNode.jjtOpen();
                this.pushNode(duckprotectScriptNode);
                this.nodeCreated = true;
                return;
            }

            DuckProtectScriptNode duckprotectScriptNode1 = this.popNode();
            duckprotectScriptNode1.jjtSetParent(duckprotectScriptNode);
            duckprotectScriptNode.jjtAddChild(duckprotectScriptNode1, ba);
        }
    }

    public int nodeArity() {
        return this.stackSize - this.currentMark;
    }

    public void pushNode(Object object) {
        this.nodes.add(object);
        this.stackSize++;
    }

    public DuckProtectScriptNode popNode() {
        List list1;
        if (--this.stackSize < this.currentMark) {
            this.currentMark = (Integer) this.marks.remove(this.marks.size() - 1);
            list1 = this.nodes;
        } else {
            list1 = this.nodes;
        }

        return (DuckProtectScriptNode) list1.remove(this.nodes.size() - 1);
    }

    public void clearNodeScope() {
        for (int i = this.stackSize; i > this.currentMark; i = this.stackSize) {
            this.popNode();
        }

        this.currentMark = (Integer) this.marks.remove(this.marks.size() - 1);
    }

    public void openNodeScope(DuckProtectScriptNode duckprotectScriptNode) {
        this.marks.add(this.currentMark);
        this.currentMark = this.stackSize;
        duckprotectScriptNode.jjtClose();
    }
}
