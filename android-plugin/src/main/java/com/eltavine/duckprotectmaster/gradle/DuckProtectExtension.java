package com.eltavine.duckprotectmaster.gradle;

import org.gradle.api.provider.Property;
import org.gradle.api.provider.SetProperty;

import java.util.Set;

public abstract class DuckProtectExtension {
    public abstract Property<Boolean> getEnabled();
    public abstract SetProperty<String> getBuildTypes();
    public abstract Property<Boolean> getStrings();
    public abstract Property<Boolean> getNumbers();
    public abstract Property<Boolean> getFlow();
    public abstract SetProperty<String> getExcludes();

    public DuckProtectExtension() {
        getEnabled().convention(true);
        getBuildTypes().convention(Set.of("release"));
        getStrings().convention(true);
        getNumbers().convention(false);
        getFlow().convention(false);
        getExcludes().convention(Set.of());
    }
}
