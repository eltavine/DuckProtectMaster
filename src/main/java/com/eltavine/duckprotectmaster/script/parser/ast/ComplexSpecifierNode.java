package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.obfuscator.exclude.DescribableSpec;
import com.eltavine.duckprotectmaster.script.ScriptEnvironment;
import com.eltavine.duckprotectmaster.script.parser.DuckProtectScriptSimpleNode;

import java.io.IOException;

public abstract class ComplexSpecifierNode extends DuckProtectScriptSimpleNode {
    public abstract boolean isLiteralName();

    public ComplexSpecifierNode(int ba) {
        super(ba);
    }

    @Override
    public void execute(Object object1, Object object) throws DuckProtectException, IOException {
        ScriptEnvironment scriptEnvironment1 = (ScriptEnvironment) object;
        this.jjtGetChild(0).execute(this, scriptEnvironment1);
    }

    public final String getChildDescription() {
        return ((DescribableSpec) this.jjtGetChild(0)).getSpecText();
    }

    public String getSpecText() {
        return ((DescribableSpec) this.jjtGetChild(0)).getSpecText();
    }
}
