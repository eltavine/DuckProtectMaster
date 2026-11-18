package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.classfile.FieldInfo;
import com.eltavine.duckprotectmaster.classfile.hierarchy.ClassRepository;
import com.eltavine.duckprotectmaster.exceptions.InvalidEditException;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.ui.component.PlatformAwareJList;
import com.eltavine.duckprotectmaster.util.ListenerRegistry;

import java.io.IOException;
import javax.swing.DefaultListModel;

public class FieldModifierListModel extends MemberPropertiesPanel {
    @Override
    public void initModifierIndices() {
        super.initModifierIndices();
        super.staticIndex = 0;
        super.finalIndex = 1;
        super.volatileIndex = 2;
        super.transientIndex = 3;
    }

    public FieldModifierListModel(FieldInfo fieldInfo, ClassRepository classRepository1, DuckProtectMainWindow duckprotectMainWindow, ListenerRegistry listenerRegistry1) {
        super(fieldInfo, classRepository1, duckprotectMainWindow, listenerRegistry1);
    }

    @Override
    public void applyAccessFlags(int ba) throws DuckProtectException, IOException {
        if ((ba & 16) != 0 && (ba & 64) != 0) {
            throw new InvalidEditException("An field cannot be final and volatile");
        }

        if (!super.memberInfo.getOwningClass().isInterface() || (ba & 8) != 0 && (ba & 16) != 0 && (ba & 1) != 0) {
            synchronized (super.classRepository) {
                super.memberInfo.setAccessFlags(ba);
            }
        } else {
            throw new InvalidEditException("Fields in Interfaces must be public, static and final");
        }
    }

    @Override
    public void renameMember(Object object) throws DuckProtectException, IOException {
        String string = (String) object;
        synchronized (super.classRepository) {
            super.classRepository.renameField((FieldInfo) super.memberInfo, string);
        }
    }

    @Override
    public int getRetainedFlagsMask() {
        return -224;
    }

    @Override
    public void populateModifierList(PlatformAwareJList platformAwareJList) {
        DefaultListModel defaultListModel = (DefaultListModel) platformAwareJList.getModel();
        defaultListModel.addElement("static");
        defaultListModel.addElement("final");
        defaultListModel.addElement("volatile");
        defaultListModel.addElement("transient");
    }
}
