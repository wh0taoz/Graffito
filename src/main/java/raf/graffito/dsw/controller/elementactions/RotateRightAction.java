package raf.graffito.dsw.controller.elementactions;

import raf.graffito.dsw.controller.AbstractGraffAction;
import raf.graffito.dsw.controller.commands.RotateElementCommand;
import raf.graffito.dsw.controller.states.SelectState;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.util.TreeUpdateType;
import raf.graffito.dsw.view.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class RotateRightAction extends AbstractGraffAction {

    public RotateRightAction() {
        putValue(NAME, "Rotate right");
        putValue(SHORT_DESCRIPTION, "Rotate element to the right");
        putValue(SMALL_ICON, loadIcon("/images/rotaterightimg.png"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        SelectState selectState = MainFrame.getInstance().getSlideView().getStateManager().getSelectState();
        Slide slide = selectState.getSlide();

        if (!selectState.getSelectedElements().isEmpty()) {
            RotateElementCommand command = new RotateElementCommand(
                    selectState.getSelectedElements(),
                    Math.toRadians(90)
            );
            ApplicationFramework.getInstance().getCommandHistory().executeCommand(command);
            slide.notifyObservers(TreeUpdateType.NODE_UPDATED);
        }
    }
}
