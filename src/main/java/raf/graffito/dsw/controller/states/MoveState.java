package raf.graffito.dsw.controller.states;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.controller.CommandHistory;
import raf.graffito.dsw.controller.commands.MoveElementCommand;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.util.TreeUpdateType;
import raf.graffito.dsw.view.SlideView;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class MoveState implements State{
    private Slide slide;
    private StateManager stateManager;
    private int startX, startY;
    private int lastX, lastY;
    private SlideView slideView;
    private CommandHistory commandHistory;
    private boolean isDragging = false;

    public MoveState(StateManager stateManager) {
        this.stateManager = stateManager;
    }

    @Override
    public void setSlide(Slide slide) {
        this.slide = slide;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        Point scaledCoords = slideView.getScaledMouseCoordinates(e);
        startX = scaledCoords.x;
        startY = scaledCoords.y;
        lastX = scaledCoords.x;
        lastY = scaledCoords.y;
        isDragging = true;
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        Point scaledCoords = slideView.getScaledMouseCoordinates(e);
        int mouseX = scaledCoords.x;
        int mouseY = scaledCoords.y;

        int dx = mouseX - lastX;
        int dy = mouseY - lastY;

        SelectState selectState = stateManager.getSelectState();

        for (Element element : selectState.getSelectedElements()) {
            element.setX(element.getX() + dx);
            element.setY(element.getY() + dy);
        }

        lastX = mouseX;
        lastY = mouseY;

        slide.notifyObservers(TreeUpdateType.NODE_UPDATED);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (isDragging) {
            SelectState selectState = stateManager.getSelectState();

            if (!selectState.getSelectedElements().isEmpty()) {
                // Get current scaled coordinates
                Point scaledCurrent = slideView.getScaledMouseCoordinates(e);

                // Calculate total movement in scaled coordinates
                int scaledTotalDx = scaledCurrent.x - startX;
                int scaledTotalDy = scaledCurrent.y - startY;

                MoveElementCommand command = new MoveElementCommand(
                        selectState.getSelectedElements(),
                        scaledTotalDx,
                        scaledTotalDy
                );
                commandHistory.executeCommand(command);
            }

            isDragging = false;
            Project currentProject = ApplicationFramework.getInstance().getActionManager().getSaveAction().getProject();
            if(currentProject != null) currentProject.setChanged(true);
        }
    }

    @Override
    public String getStateName() {
        return "Move mode";
    }
}