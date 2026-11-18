package com.eltavine.duckprotectmaster.script.parser.ast;

import com.eltavine.duckprotectmaster.obfuscator.exclude.QualifiedNameMatcher;
import com.eltavine.duckprotectmaster.util.DuckProtectStringUtils;

public class WildcardNameNode extends ScriptValueNode implements QualifiedNameMatcher {
    @Override
    public final boolean matchesName(String string) {
        return DuckProtectStringUtils.matchesWildcard(string, this.value);
    }

    public WildcardNameNode(int ba) {
        super(ba);
    }

    @Override
    public final String getSpecText() {
        return this.value;
    }

    public boolean isExactName() {
        return this.value.indexOf("*") == -1;
    }
}
