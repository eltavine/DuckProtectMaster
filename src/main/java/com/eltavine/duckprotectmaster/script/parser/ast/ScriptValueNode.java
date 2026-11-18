package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public abstract class ScriptValueNode extends DuckProtectScriptSimpleNode {
    public String value;

    public final void setValue(String string) {
        this.value = string;
    }

    public ScriptValueNode(int ba) {
        super(ba);
    }

    @Override
    public void execute(Object object, Object object1) throws DuckProtectException, IOException {
    }

    public final String getValue() {
        return this.value;
    }
}
