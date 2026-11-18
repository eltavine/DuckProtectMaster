package com.eltavine.duckprotectmaster.classfile.hierarchy;

import com.eltavine.duckprotectmaster.config.HiddenOptionFlags;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.util.NodeVisitor;
import com.eltavine.duckprotectmaster.util.ObservableModel;
import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ClassPathReaderCache implements NodeVisitor {
    private Map classCache;
    public ClassPathResolver resolver;
    public boolean resolverRetained = false;
    public DuckProtectClasspath classpath;
    public final boolean caseSensitive;

    public static ClassPathResolver getResolver(ClassPathReaderCache classPathReaderCache) {
        return classPathReaderCache.resolver;
    }

    public ClassPathReaderCache(DuckProtectClasspath duckprotectClasspath, boolean caseSensitive) throws DuckProtectException, IOException {
        this.classpath = duckprotectClasspath;
        this.caseSensitive = caseSensitive;
        duckprotectClasspath.addObserver(this);
        this.reset();
    }

    public void close() {
        if (this.resolver != null) {
            this.resolver.close();
        }

        if (this.classpath != null) {
            this.classpath.closeJrtFileSystem();
        }

        this.classCache = null;
    }

    public static Map getClassCache(ClassPathReaderCache classPathReaderCache) {
        return classPathReaderCache.classCache;
    }

    public static boolean setResolverRetained(ClassPathReaderCache classPathReaderCache) {
        return classPathReaderCache.resolverRetained = true;
    }

    public void reset() throws DuckProtectException, IOException {
        if (!this.resolverRetained && this.resolver != null) {
            this.resolver.close();
        }

        this.resolver = new ClassPathResolver(this.classpath.getClasspath());
        this.resolverRetained = false;
        this.classCache = HiddenOptionFlags.USE_PARALLEL ? new ConcurrentHashMap() : DuckProtectUtils.createHashMap();
    }

    public Integer getClasspathRelease() {
        return this.classpath.getReleaseVersion();
    }

    public static void resetCache(ClassPathReaderCache classPathReaderCache) throws DuckProtectException, IOException {
        classPathReaderCache.reset();
    }

    public static DuckProtectClasspath getClasspath(ClassPathReaderCache classPathReaderCache) {
        return classPathReaderCache.classpath;
    }

    @Override
    public void handleObservedChange(ObservableModel observableModel1, Object object, Object object1, Object object2) throws DuckProtectException, IOException {
        this.reset();
    }
}
