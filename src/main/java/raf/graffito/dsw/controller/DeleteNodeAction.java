package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.view.GraffTreeImplementation;

import java.awt.event.ActionEvent;

public class DeleteNodeAction extends AbstractGraffAction{
    public DeleteNodeAction() {
        putValue(SMALL_ICON, loadIcon("/images/delete.png"));
        putValue(NAME, "Delete Node");
        putValue(SHORT_DESCRIPTION, "Delete Node");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        GraffTreeImplementation tree = ApplicationFramework.getInstance().getGraffTree();
        tree.removeNode();
    }
}
