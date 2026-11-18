package com.eltavine.duckprotectmaster.xml;

import com.eltavine.duckprotectmaster.classfile.ClassFileBase;
import com.eltavine.duckprotectmaster.classfile.ProgramClass;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.util.ObservableHolder;

import java.io.IOException;

public interface XmlClassReferenceHandler {
    void handleQualifiedClassTag(Object object, ProgramClass programClass1) throws DuckProtectException, IOException;

    void handlePropertyAttribute(XmlElementNode xmlElementNode, ProgramClass programClass1, String string) throws DuckProtectException, IOException;

    void handleConstantAttribute(Object object, ProgramClass programClass1, Object object1, ObservableHolder observableHolder) throws DuckProtectException, IOException;

    void handleResourceLocation(Object object, Object object1) throws DuckProtectException, IOException;

    void reportWarning(Object object, Object object1);

    void handleFactoryAttribute(Object object, ProgramClass programClass1, Object object1, ObservableHolder observableHolder) throws DuckProtectException, IOException;

    boolean handleAnnotatedEventHandler(XmlElementNode xmlElementNode, Object object, String string, ObservableHolder observableHolder) throws DuckProtectException, IOException;

    void handleSimpleClassTag(Object object, ProgramClass programClass1) throws DuckProtectException, IOException;

    void handleStaticPropertyAttribute(XmlElementNode xmlElementNode, ProgramClass programClass1, String string, Object object, String string1) throws DuckProtectException, IOException;

    boolean handleControllerFieldId(
            XmlElementNode xmlElementNode, ProgramClass programClass1, ClassFileBase classFileBase, Object object, String string, ObservableHolder observableHolder
    ) throws DuckProtectException, IOException;

    void handleControllerAttribute(Object object, Object object1, Object object2, Object object3) throws DuckProtectException, IOException;

    boolean handleAnnotatedFieldId(XmlElementNode xmlElementNode, ClassFileBase classFileBase, Object object, String string, ObservableHolder observableHolder) throws DuckProtectException, IOException;

    void handlePropertyTag(XmlElementNode xmlElementNode, ProgramClass programClass1) throws DuckProtectException, IOException;

    void handleStaticPropertyTag(XmlElementNode xmlElementNode, ProgramClass programClass1, Object object, String string) throws DuckProtectException, IOException;

    void handleResolvedClassElement(Object object, Object object1);

    boolean handleControllerEventHandler(
            XmlElementNode xmlElementNode, ProgramClass programClass1, Object object, String string, ObservableHolder observableHolder
    ) throws DuckProtectException, IOException;
}
