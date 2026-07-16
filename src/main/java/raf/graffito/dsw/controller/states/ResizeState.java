package raf.graffito.dsw.controller.states;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.controller.CommandHistory;
import raf.graffito.dsw.controller.commands.ResizeElementCommand;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.util.TreeUpdateType;
import raf.graffito.dsw.view.SlideView;

import java.awt.*;
import java.awt.event.MouseEvent;

@Getter
@Setter
public class ResizeState implements State{
    private Slide slide;
    private StateManager stateManager;
    private Element resizingElement = null;
    private int pressX, pressY;
    private int originalX, originalY, originalWidth, originalHeight;
    private ResizeHandle activeHandle = null;
    private SlideView slideView;
    private CommandHistory commandHistory;

    private static final int HANDLE_SIZE = 6;

    public ResizeState(StateManager stateManager) {
        this.stateManager = stateManager;
    }

    @Override
    public void setSlide(Slide slide) {
        this.slide = slide;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        Point scaledCoords = slideView.getScaledMouseCoordinates(e);
        pressX = scaledCoords.x;
        pressY = scaledCoords.y;

        SelectState selectState = stateManager.getSelectState();

        if (selectState.getSelectedElements().size() != 1) {
            return;
        }

        resizingElement = selectState.getSelectedElements().get(0);

        // Transform click coordinates to unrotated space if rotated
        Point unrotatedClick = transformToUnrotatedSpace(pressX, pressY, resizingElement);
        activeHandle = getClickedHandle(unrotatedClick.x, unrotatedClick.y, resizingElement);

        if (activeHandle != null) {
            originalX = resizingElement.getX();
            originalY = resizingElement.getY();
            originalWidth = resizingElement.getWidth();
            originalHeight = resizingElement.getHeight();
        } else {
            resizingElement = null;
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (resizingElement == null || activeHandle == null) {
            return;
        }

        Point scaledCoords = slideView.getScaledMouseCoordinates(e);
        int mouseX = scaledCoords.x;
        int mouseY = scaledCoords.y;

        // Transform to unrotated space
        Point unrotatedMouse = transformToUnrotatedSpace(mouseX, mouseY, resizingElement);

        int dx = unrotatedMouse.x - (int)transformToUnrotatedSpace(pressX, pressY, resizingElement).x;
        int dy = unrotatedMouse.y - (int)transformToUnrotatedSpace(pressY, pressY, resizingElement).y;

        switch (activeHandle) {
            case TOP_LEFT:
                resizingElement.setX(originalX + dx);
                resizingElement.setY(originalY + dy);
                resizingElement.setWidth(originalWidth - dx);
                resizingElement.setHeight(originalHeight - dy);
                break;
            case TOP_RIGHT:
                resizingElement.setY(originalY + dy);
                resizingElement.setWidth(originalWidth + dx);
                resizingElement.setHeight(originalHeight - dy);
                break;
            case BOTTOM_LEFT:
                resizingElement.setX(originalX + dx);
                resizingElement.setWidth(originalWidth - dx);
                resizingElement.setHeight(originalHeight + dy);
                break;
            case BOTTOM_RIGHT:
                resizingElement.setWidth(originalWidth + dx);
                resizingElement.setHeight(originalHeight + dy);
                break;
        }

        slide.notifyObservers(TreeUpdateType.NODE_UPDATED);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (resizingElement != null && activeHandle != null) {
            ResizeElementCommand command = new ResizeElementCommand(
                    resizingElement,
                    originalX, originalY, originalWidth, originalHeight,
                    resizingElement.getX(), resizingElement.getY(),
                    resizingElement.getWidth(), resizingElement.getHeight()
            );
            commandHistory.executeCommand(command);
            Project currentProject = ApplicationFramework.getInstance().getActionManager().getSaveAction().getProject();
            if(currentProject != null) currentProject.setChanged(true);
        }

        resizingElement = null;
        activeHandle = null;
    }

    private Point transformToUnrotatedSpace(int x, int y, Element element) {
        double angle = element.getRotationAngle();

        // If not rotated, return as-is
        if (Math.abs(angle) < 0.01) {
            return new Point(x, y);
        }

        // Center of element
        double cx = element.getX() + element.getWidth() / 2.0;
        double cy = element.getY() + element.getHeight() / 2.0;

        // Transform point to element's coordinate system
        double dx = x - cx;
        double dy = y - cy;

        // Rotate back (negative angle)
        double rotatedX = dx * Math.cos(-angle) - dy * Math.sin(-angle);
        double rotatedY = dx * Math.sin(-angle) + dy * Math.cos(-angle);

        // Transform back to global coordinates
        int globalX = (int)(cx + rotatedX);
        int globalY = (int)(cy + rotatedY);

        return new Point(globalX, globalY);
    }

    private ResizeHandle getClickedHandle(int x, int y, Element element) {
        int ex = element.getX();
        int ey = element.getY();
        int ew = element.getWidth();
        int eh = element.getHeight();

        if (isNearPoint(x, y, ex, ey)) {
            return ResizeHandle.TOP_LEFT;
        }
        if (isNearPoint(x, y, ex + ew, ey)) {
            return ResizeHandle.TOP_RIGHT;
        }
        if (isNearPoint(x, y, ex, ey + eh)) {
            return ResizeHandle.BOTTOM_LEFT;
        }
        if (isNearPoint(x, y, ex + ew, ey + eh)) {
            return ResizeHandle.BOTTOM_RIGHT;
        }

        return null;
    }

    private boolean isNearPoint(int x, int y, int px, int py) {
        return Math.abs(x - px) <= HANDLE_SIZE && Math.abs(y - py) <= HANDLE_SIZE;
    }

    @Override
    public String getStateName() {
        return "Resize mode";
    }

    private enum ResizeHandle {
        TOP_LEFT, TOP_RIGHT, BOTTOM_LEFT, BOTTOM_RIGHT
    }
}