package com.eltavine.duckprotectmaster.config;

/** Immutable platform inputs for one Android compilation. */
public final class AndroidTargetConfig {
    public final int minSdk;
    public final int compileSdk;
    public final String libraryPath;

    public AndroidTargetConfig(int minSdk, int compileSdk, String libraryPath) {
        if (minSdk < 21 || compileSdk < minSdk) {
            throw new IllegalArgumentException("Unsupported Android SDK range " + minSdk + ".." + compileSdk);
        }
        if (libraryPath == null || libraryPath.isEmpty()) {
            throw new IllegalArgumentException("Android library path is empty");
        }
        this.minSdk = minSdk;
        this.compileSdk = compileSdk;
        this.libraryPath = libraryPath;
    }
}
