package raf.graffito.dsw.controller.elementactions;

import raf.graffito.dsw.controller.AbstractGraffAction;
import raf.graffito.dsw.view.MainFrame;

import java.awt.event.ActionEvent;

public class SelectAction extends AbstractGraffAction {

    public SelectAction() {
        putValue(NAME, "Select");
        putValue(SHORT_DESCRIPTION, "Select element");
        putValue(SMALL_ICON, loadIcon("/images/selectimg.png"));
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getSlideView().getStateManager().setSelectState();
    }
}
