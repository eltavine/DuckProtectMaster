package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

public abstract class DuckProtectScriptParameterNode extends DuckProtectScriptSimpleNode {
    public abstract String getParameterName();

    public abstract int getValueCount();

    public DuckProtectScriptParameterNode(int ba) {
        super(ba);
    }

    public abstract String getValue(int ba);
}
