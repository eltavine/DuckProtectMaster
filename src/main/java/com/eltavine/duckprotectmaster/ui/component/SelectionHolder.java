package com.eltavine.duckprotectmaster.ui.component;

import com.eltavine.duckprotectmaster.exceptions.DuckProtectException;
import com.eltavine.duckprotectmaster.util.NodeVisitor;
import com.eltavine.duckprotectmaster.util.ObservableHolder;
import com.eltavine.duckprotectmaster.util.ObservableModel;
import com.eltavine.duckprotectmaster.util.VisitableNode;

import java.io.IOException;

public class SelectionHolder extends ObservableHolder implements NodeVisitor {
    public void selectNode(VisitableNode visitableNode) throws DuckProtectException, IOException {
        this.setSelectedNode(visitableNode);
    }

    @Override
    public void setValue(Object object) throws DuckProtectException, IOException {
        this.selectNode((VisitableNode) object);
    }

    @Override
    public void handleObservedChange(ObservableModel observableModel1, Object object, Object object1, Object object2) throws DuckProtectException, IOException {
        this.setChanged();
        this.notifyObservers(object, object1, object2);
    }

    public void setSelectedNode(VisitableNode visitableNode) throws DuckProtectException, IOException {
        if (visitableNode != this.value) {
            if (this.value != null) {
                ((VisitableNode) this.value).removeObserver(this);
            }

            super.setValue(visitableNode);
            if (visitableNode != null) {
                visitableNode.addObserver(this);
            }
        }
    }

    public SelectionHolder() throws DuckProtectException, IOException {
    }

    public VisitableNode getSelectedNode() {
        return (VisitableNode) super.getValue();
    }
}
