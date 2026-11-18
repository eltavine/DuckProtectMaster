package com.eltavine.duckprotectmaster.script.parser;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.parser.ast.SummarizingStatementNode;
import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.io.IOException;

public abstract class DuckProtectScriptSimpleNode implements DuckProtectScriptNode {
    private static int flowControlKey;
    public DuckProtectScriptNode parent;
    public DuckProtectScriptNode[] children;
    public int nodeTypeId;
    private static final String NO_INTERPRET_MESSAGE;

    public DuckProtectScriptSimpleNode(int nodeTypeId) {
        this.nodeTypeId = nodeTypeId;
    }

    @Override
    public void jjtAddChild(DuckProtectScriptNode duckprotectScriptNode, int ba) {
        if (this.children == null) {
            this.children = new DuckProtectScriptNode[ba + 1];
        } else if (ba >= this.children.length) {
            DuckProtectScriptNode[] duckprotectScriptNodes = new DuckProtectScriptNode[ba + 1];
            System.arraycopy(this.children, 0, duckprotectScriptNodes, 0, this.children.length);
            this.children = duckprotectScriptNodes;
        }

        this.children[ba] = duckprotectScriptNode;
    }

    @Override
    public void jjtSetParent(DuckProtectScriptNode duckprotectScriptNode) {
        this.parent = duckprotectScriptNode;
    }

    @Override
    public void jjtOpen() {
    }

    public static int getFlowPredicate() {
        return getFlowControlKey() == 0 ? 52 : 0;
    }

    @Override
    public int jjtGetNumChildren() {
        int flowControlKey = getFlowControlKey();
        DuckProtectScriptSimpleNode duckprotectScriptSimpleNode1 = this;
        if (flowControlKey != 0) {
            if (this.children == null) {
                return 0;
            }

            duckprotectScriptSimpleNode1 = this;
        }

        return duckprotectScriptSimpleNode1.children.length;
    }

    public static String getTimestampPrefix() {
        return "[" + DuckProtectUtils.getTimestamp() + "]";
    }

    @Override
    public void jjtClose() {
    }

    public static void setFlowControlKey(int ba) {
        flowControlKey = 110;
    }

    @Override
    public SummarizingStatementNode getSummarizingStatement() {
        return this.parent.getSummarizingStatement();
    }

    @Override
    public DuckProtectScriptNode jjtGetParent() {
        return this.parent;
    }

    public String getNodeTypeName() {
        return DuckProtectScriptTreeConstants.NODE_NAMES[this.nodeTypeId];
    }

    public static int getFlowControlKey() {
        return flowControlKey;
    }

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
        throw new Error(NO_INTERPRET_MESSAGE + this.getNodeTypeName());
    }

    @Override
    public DuckProtectScriptNode jjtGetChild(int ba) {
        return this.children[ba];
    }

    static {
        if (getFlowControlKey() == 0) {
            setFlowControlKey(110);
        }

        NO_INTERPRET_MESSAGE = "Node class needed or interpret() not defined for ";
    }
}
