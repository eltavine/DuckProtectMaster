package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.ui.component.PlatformAwareJList;
import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class BrowserClassListListener implements ActionListener, ListSelectionListener {
    public DuckProtectMainWindow mainWindow;

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
    }

    public BrowserClassListListener(DuckProtectMainWindow duckprotectMainWindow) {
        this.mainWindow = duckprotectMainWindow;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        try {
            PlatformAwareJList platformAwareJList = (PlatformAwareJList) listSelectionEvent.getSource();
            if (!listSelectionEvent.getValueIsAdjusting()) {
                int selectedIndex = platformAwareJList.getSelectedIndex();
                if (selectedIndex > -1) {
                    this.mainWindow.selectClass(selectedIndex);
                }
            }
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }
}
