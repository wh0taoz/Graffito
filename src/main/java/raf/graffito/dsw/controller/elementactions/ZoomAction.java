package raf.graffito.dsw.controller.elementactions;

import raf.graffito.dsw.controller.AbstractGraffAction;
import raf.graffito.dsw.view.MainFrame;

import java.awt.event.ActionEvent;

public class ZoomAction extends AbstractGraffAction {
    public ZoomAction() {
        putValue(NAME, "Zoom");
        putValue(SHORT_DESCRIPTION, "Zoom slide");
        putValue(SMALL_ICON, loadIcon("/images/zoomimg.png"));
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getSlideView().getStateManager().setZoomState();
    }
}
