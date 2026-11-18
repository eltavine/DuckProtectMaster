package com.eltavine.duckprotectmaster.ui;

import com.eltavine.duckprotectmaster.GuiResources;
import com.eltavine.duckprotectmaster.classfile.ClassFileComponent;
import com.eltavine.duckprotectmaster.classfile.FieldInfo;
import com.eltavine.duckprotectmaster.classfile.MethodInfo;
import com.eltavine.duckprotectmaster.classfile.ProgramClass;
import com.eltavine.duckprotectmaster.config.HiddenOptionFlags;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.exceptions.DuckProtectProcessingException;
import com.eltavine.duckprotectmaster.ui.component.EdtCallback;
import com.eltavine.duckprotectmaster.ui.component.EdtCallbackInvoker;
import com.eltavine.duckprotectmaster.ui.component.SelectionHolder;
import com.eltavine.duckprotectmaster.ui.component.DuckProtectScrollPane;
import com.eltavine.duckprotectmaster.util.MutableInt;
import com.eltavine.duckprotectmaster.util.NodeVisitor;
import com.eltavine.duckprotectmaster.util.ObservableModel;

import java.io.IOException;
import javax.swing.JTextArea;

public class BrowserTextViewUpdater implements NodeVisitor, EdtCallback {
    public static final String LINE_SEPARATOR = HiddenOptionFlags.LINE_SEPARATOR;
    public static final String TRUNCATED_NOTICE = LINE_SEPARATOR + LINE_SEPARATOR + "Only the first " + 512000 + " bytes shown";
    public SelectionHolder selectionHolder;
    public JTextArea textArea;
    public DuckProtectScrollPane scrollPane;

    @Override
    public void handleChangeOnEdt(Object object, Object object1, Object object2, Object object3) throws DuckProtectException, IOException {
        ClassFileComponent classFileComponent = (ClassFileComponent) ((SelectionHolder) object).getSelectedNode();
        if (classFileComponent != null) {
            if (object1 != null && object1 instanceof MutableInt && ((MutableInt) object1).getValue() == 3 && classFileComponent instanceof ProgramClass) {
                return;
            }

            try {
                String string = classFileComponent.formatDeclaration();
                String string1;
                char ba;
                char bb;
                if (string.length() > 512000) {
                    string = string.substring(0, 512000) + TRUNCATED_NOTICE;
                    string1 = string;
                    ba = 0;
                    bb = '?';
                } else {
                    string1 = string;
                    ba = 0;
                    bb = '?';
                }

                string = string1.replace(ba, bb);
                this.textArea.setText(string);
                this.textArea.setCaretPosition(0);
                if (classFileComponent instanceof ProgramClass) {
                    this.textArea.setToolTipText(GuiResources.getTooltipText("BROWSER_VIEW_CLASS"));
                } else if (classFileComponent instanceof FieldInfo) {
                    this.textArea.setToolTipText(GuiResources.getTooltipText("BROWSER_VIEW_FIELD"));
                } else if (classFileComponent instanceof MethodInfo) {
                    this.textArea.setToolTipText(GuiResources.getTooltipText("BROWSER_VIEW_METHOD"));
                } else {
                    this.textArea.setToolTipText("");
                }
            } catch (DuckProtectProcessingException duckprotectProcessingException) {
            }
        } else {
            this.textArea.setText("");
        }
    }

    @Override
    public void handleObservedChange(ObservableModel observableModel1, Object object, Object object1, Object object2) throws DuckProtectException, IOException {
        new EdtCallbackInvoker(this, observableModel1, object, object1, object2);
    }

    public BrowserTextViewUpdater(SelectionHolder selectionHolder1, JTextArea jTextArea, DuckProtectScrollPane duckprotectScrollPane) {
        this.selectionHolder = selectionHolder1;
        this.textArea = jTextArea;
        this.scrollPane = duckprotectScrollPane;
        this.textArea.setEditable(false);
        selectionHolder1.addObserver(this);
    }
}
