package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.classfile.constpool.NumericConstantEntry;
import com.eltavine.duckprotectmaster.ui.component.ClassConstantsNode;

import javax.swing.JList;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class ConstantsListSelectionListener implements ListSelectionListener {
    public DuckProtectMainWindow mainWindow;
    public ClassConstantsNode constantsNode;

    public ConstantsListSelectionListener(ClassConstantsNode classConstantsNode, DuckProtectMainWindow duckprotectMainWindow) {
        this.mainWindow = duckprotectMainWindow;
        this.constantsNode = classConstantsNode;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        if (!listSelectionEvent.getValueIsAdjusting()) {
            int selectedIndex = ((JList) listSelectionEvent.getSource()).getSelectedIndex();
            if (selectedIndex > -1) {
                NumericConstantEntry numericConstantEntry = this.constantsNode.getConstant(selectedIndex);
                this.mainWindow.showConstantEditor(numericConstantEntry, this.constantsNode.getDuplicateStrings());
            }
        }
    }
}
