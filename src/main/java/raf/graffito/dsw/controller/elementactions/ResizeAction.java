package raf.graffito.dsw.controller.elementactions;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.controller.AbstractGraffAction;
import raf.graffito.dsw.view.MainFrame;

import java.awt.event.ActionEvent;

@Getter
@Setter
public class ResizeAction extends AbstractGraffAction {
    public ResizeAction() {
        putValue(NAME, "Resize Image");
        putValue(SHORT_DESCRIPTION, "Resize Image");
        putValue(SMALL_ICON, loadIcon("/images/resizeimg.png"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getSlideView().getStateManager().setResizeState();
    }
}
