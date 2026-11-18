package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.ui.component.PlatformAwareJList;
import com.eltavine.duckprotectmaster.ui.component.SelectionChangeReceiver;
import com.eltavine.duckprotectmaster.util.ObservableHolder;
import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class SelectionDeltaListener implements ListSelectionListener {
    public int[] previousSelection = new int[0];
    public SelectionChangeReceiver selectionReceiver;

    public SelectionDeltaListener(SelectionChangeReceiver selectionChangeReceiver) {
        this.selectionReceiver = selectionChangeReceiver;
    }

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        try {
            int[] selectedIndices = ((PlatformAwareJList) listSelectionEvent.getSource()).getSelectedIndices();
            ObservableHolder observableHolder = new ObservableHolder();
            ObservableHolder observableHolder1 = new ObservableHolder();
            DuckProtectUtils.diffSortedIntArrays(this.previousSelection, selectedIndices, observableHolder, observableHolder1);
            this.selectionReceiver.handleSelectionDelta((int[]) observableHolder.getValue(), (int[]) observableHolder1.getValue());
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    public void setPreviousSelection(int[] previousSelection) {
        this.previousSelection = previousSelection;
    }
}
