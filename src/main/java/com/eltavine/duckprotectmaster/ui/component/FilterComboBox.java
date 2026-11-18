package com.eltavine.duckprotectmaster.ui.component;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;

public class FilterComboBox extends JComboBox implements ItemListener, FileChooserComponent {
    public DefaultComboBoxModel comboModel;

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        if (itemEvent.getStateChange() == 1) {
            DuckProtectFileFilter duckprotectFileFilter = (DuckProtectFileFilter) this.getSelectedItem();
            this.firePropertyChange("fileFilterChanged", null, duckprotectFileFilter);
        }
    }

    public void initFilters(DuckProtectFileFilter[] duckprotectFileFilters) {
        this.comboModel = new DefaultComboBoxModel();
        FilterComboBox filterComboBox2;
        DefaultComboBoxModel defaultComboBoxModel;
        if (duckprotectFileFilters != null && duckprotectFileFilters.length != 0) {
            for (int i = 0; i < duckprotectFileFilters.length; i++) {
                this.comboModel.addElement(duckprotectFileFilters[i]);
            }

            filterComboBox2 = this;
            defaultComboBoxModel = this.comboModel;
        } else {
            this.comboModel.addElement(new AllFilesFilter());
            filterComboBox2 = this;
            defaultComboBoxModel = this.comboModel;
        }

        filterComboBox2.setModel(defaultComboBoxModel);
        this.setSelectedIndex(0);
        this.addItemListener(this);
        this.setToolTipText("File types to display");
    }

    public FilterComboBox(DuckProtectFileFilter[] duckprotectFileFilters) {
        DuckProtectFileFilter[] duckprotectFileFilters1 = duckprotectFileFilters;
        this.initFilters(duckprotectFileFilters1);
    }
}
