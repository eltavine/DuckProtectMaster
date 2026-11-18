package com.eltavine.duckprotectmaster.obfuscator.exclude;

public interface QualifiedNameMatcher extends DescribableSpec {
    boolean matchesName(String string);
}
