package com.eltavine.duckprotectmaster.xml;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.util.DuckProtectStringUtils;

import java.io.IOException;

public class WildcardStringMatcher implements DescriptorMatcher {
    public static final DescriptorMatcher MATCH_ALL = new WildcardStringMatcher("*");
    public final String pattern;

    public WildcardStringMatcher(String string) {
        this.pattern = string;
    }

    @Override
    public boolean matchesDescriptor(String string) throws DuckProtectException, IOException {
        return DuckProtectStringUtils.matchesWildcard(string, this.pattern);
    }
}
