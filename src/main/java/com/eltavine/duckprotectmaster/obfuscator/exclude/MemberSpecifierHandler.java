package com.eltavine.duckprotectmaster.obfuscator.exclude;

import com.eltavine.duckprotectmaster.script.parser.ast.ASTComplexFieldSpecifier;

public interface MemberSpecifierHandler {
    void setFieldSpecifier(ASTComplexFieldSpecifier aSTComplexFieldSpecifier);

    void setFieldType(String string);
}
