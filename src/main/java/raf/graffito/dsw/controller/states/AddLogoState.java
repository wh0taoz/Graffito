package raf.graffito.dsw.controller.states;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.controller.CommandHistory;
import raf.graffito.dsw.controller.commands.AddLogoCommand;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.LogoElement;
import raf.graffito.dsw.model.message.MessageType;
import raf.graffito.dsw.util.TreeUpdateType;
import raf.graffito.dsw.view.MainFrame;
import raf.graffito.dsw.view.SlideView;

import java.awt.*;
import java.awt.event.MouseEvent;

@Setter
@Getter
public class AddLogoState implements State {
    private LogoElement logo;
    private Slide slide;
    private SlideView slideView;
    private CommandHistory commandHistory;
    private Project currentProject;
    private boolean isDrawing = false;

    @Override
    public void mousePressed(MouseEvent e) {
        if (!slide.hasEnoughSpace()) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Not enough space on the slide!", MessageType.ERROR);
            return;
        }
        Point scaledCoords = slideView.getScaledMouseCoordinates(e);

        logo = new LogoElement("Logo_" + System.currentTimeMillis());
        logo.getPath().add(new Point(scaledCoords.x, scaledCoords.y));
        isDrawing = true;
        currentProject = ApplicationFramework.getInstance().getActionManager().getSaveAction().getProject();
        if (currentProject != null) currentProject.setChanged(true);
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (logo != null && isDrawing) {
            Point scaledCoords = slideView.getScaledMouseCoordinates(e);
            logo.getPath().add(new Point(scaledCoords.x, scaledCoords.y));
            slideView.repaint();
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (logo != null && isDrawing && !logo.getPath().isEmpty()) {
            AddLogoCommand command = new AddLogoCommand(slide, logo);
            commandHistory.executeCommand(command);
            logo = null;
            isDrawing = false;
            currentProject = ApplicationFramework.getInstance().getActionManager().getSaveAction().getProject();
            if (currentProject != null) currentProject.setChanged(true);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // No longer needed - use mousePressed instead
    }

    @Override
    public String getStateName() {
        return "Add logo mode";
    }
}