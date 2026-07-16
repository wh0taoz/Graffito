package raf.graffito.dsw.controller.elementactions;

import raf.graffito.dsw.controller.AbstractGraffAction;
import raf.graffito.dsw.controller.states.AddImageState;
import raf.graffito.dsw.controller.states.StateManager;
import raf.graffito.dsw.view.MainFrame;

import java.awt.event.ActionEvent;

public class AddImageAction extends AbstractGraffAction {

    public AddImageAction() {
        putValue(NAME, "Add Image");
        putValue(SHORT_DESCRIPTION, "Load and add image to slide");
        putValue(SMALL_ICON, loadIcon("/images/elimage.png"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        StateManager stateManager = MainFrame.getInstance()
                .getSlideView()
                .getStateManager();

        stateManager.setAddImageState();
        AddImageState imageState = stateManager.getAddImageState();
        imageState.selectAndLoadImages();
    }
}