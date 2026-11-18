package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;

import java.io.IOException;

public abstract class DelegatingParameterNode extends DuckProtectScriptParameterNode {
    public SingleValueParameterNode valueParameter;

    @Override
    public int getValueCount() {
        return this.valueParameter.getValueCount();
    }

    @Override
    public void execute(Object object1, Object object) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object;
        this.valueParameter = (SingleValueParameterNode) this.jjtGetChild(0);
        this.valueParameter.execute(this, scriptEnvironment1);
    }

    public DelegatingParameterNode(int ba) {
        super(ba);
    }

    @Override
    public String getParameterName() {
        return this.valueParameter.getParameterName();
    }

    @Override
    public String getValue(int ba) {
        return this.valueParameter.getValue(ba);
    }
}
