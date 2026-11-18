package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.ui.component.PlatformAwareJList;
import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class ClassPropertiesSelectionListener implements ActionListener, ListSelectionListener {
    public DuckProtectMainWindow mainWindow;

    public ClassPropertiesSelectionListener(DuckProtectMainWindow duckprotectMainWindow) {
        this.mainWindow = duckprotectMainWindow;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        try {
            if (!listSelectionEvent.getValueIsAdjusting()) {
                PlatformAwareJList platformAwareJList = (PlatformAwareJList) listSelectionEvent.getSource();
                if (platformAwareJList.getSelectedIndex() > -1) {
                    this.mainWindow.showClassProperty(platformAwareJList.getSelectedIndex(), listSelectionEvent);
                }
            }
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }
}
