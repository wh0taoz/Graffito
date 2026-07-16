package raf.graffito.dsw.controller.elementactions;

import raf.graffito.dsw.controller.AbstractGraffAction;
import raf.graffito.dsw.view.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class DeleteAction extends AbstractGraffAction {

    public DeleteAction() {
        putValue(NAME, "Delete");
        putValue(SHORT_DESCRIPTION, "Delete element");
        putValue(SMALL_ICON, loadIcon("/images/eldeleteimg.png"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getSlideView().getStateManager().setDeleteState();
    }
}
