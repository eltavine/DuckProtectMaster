package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.classfile.MemberInfo;
import com.eltavine.duckprotectmaster.ui.component.MemberListNode;
import com.eltavine.duckprotectmaster.util.DuckProtectUtils;

import javax.swing.JList;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class BrowserMemberListListener implements ListSelectionListener {
    public DuckProtectMainWindow mainWindow;
    public MemberListNode memberListNode;

    @Override
    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        try {
            if (!listSelectionEvent.getValueIsAdjusting()) {
                int selectedIndex = ((JList) listSelectionEvent.getSource()).getSelectedIndex();
                if (selectedIndex > -1) {
                    MemberInfo memberInfo1 = this.memberListNode.getMember(selectedIndex);
                    this.mainWindow.showMemberProperties(memberInfo1);
                }
            }
        } catch (Throwable throwable) {
            throw DuckProtectUtils.<RuntimeException>sneakyThrow(throwable);
        }
    }

    public BrowserMemberListListener(MemberListNode memberListNode1, DuckProtectMainWindow duckprotectMainWindow) {
        this.mainWindow = duckprotectMainWindow;
        this.memberListNode = memberListNode1;
    }
}
