package com.eltavine.duckprotectmaster.xml;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;

import java.io.IOException;

public interface DescriptorMatcher {
    boolean matchesDescriptor(String string) throws DuckProtectException, IOException;
}
