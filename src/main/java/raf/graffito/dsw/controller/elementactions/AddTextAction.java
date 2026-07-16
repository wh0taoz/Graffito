package raf.graffito.dsw.controller.elementactions;

import raf.graffito.dsw.controller.AbstractGraffAction;
import raf.graffito.dsw.view.MainFrame;

import java.awt.event.ActionEvent;

public class AddTextAction extends AbstractGraffAction {
    public AddTextAction() {
        putValue(NAME, "Add Text");
        putValue(SHORT_DESCRIPTION, "Add text to slide");
        putValue(SMALL_ICON, loadIcon("/images/textimg.png"));
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getSlideView().getStateManager().setAddTextState();
    }
}
