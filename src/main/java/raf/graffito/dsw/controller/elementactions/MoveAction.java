package raf.graffito.dsw.controller.elementactions;

import raf.graffito.dsw.controller.AbstractGraffAction;
import raf.graffito.dsw.view.MainFrame;

import java.awt.event.ActionEvent;

public class MoveAction extends AbstractGraffAction {

    public MoveAction() {
        putValue(NAME, "Move");
        putValue(SHORT_DESCRIPTION, "Move element");
        putValue(SMALL_ICON, loadIcon("/images/moveimg.png"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getSlideView().getStateManager().setMoveState();
    }
}