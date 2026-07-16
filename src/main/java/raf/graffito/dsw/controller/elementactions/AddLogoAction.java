package raf.graffito.dsw.controller.elementactions;

import raf.graffito.dsw.controller.AbstractGraffAction;
import raf.graffito.dsw.view.MainFrame;

import java.awt.event.ActionEvent;

public class AddLogoAction extends AbstractGraffAction {

    public AddLogoAction() {
        putValue(NAME, "Add Logo");
        putValue(SHORT_DESCRIPTION, "Add logo to slide");
        putValue(SMALL_ICON, loadIcon("/images/logoimg.png"));
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getSlideView().getStateManager().setAddLogoState();
    }
}
