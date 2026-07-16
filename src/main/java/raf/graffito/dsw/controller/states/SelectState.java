package raf.graffito.dsw.controller.states;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.util.TreeUpdateType;
import raf.graffito.dsw.view.SlideView;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class SelectState implements State{
    private Element draggedElement = null;
    private final List<Element> selectedElements = new ArrayList<>();

    private int pressX, pressY;
    private int lastX, lastY;

    private Rectangle selectionRect = null;
    private Slide slide;
    private SlideView slideView;

    @Override
    public void mousePressed(MouseEvent e) {
        Point scaledCoords = slideView.getScaledMouseCoordinates(e);

        pressX = scaledCoords.x;
        pressY = scaledCoords.y;
        lastX = pressX;
        lastY = pressY;

        //System.out.println("SelectState: Clicked at (" + pressX + "," + pressY + ")");

        Element clicked = slide.elementAt(pressX, pressY);

        //System.out.println("SelectState: elementAt returned: " + clicked);

        if (clicked != null) {
            selectedElements.clear();
            selectedElements.add(clicked);
            draggedElement = null;
            selectionRect = null;
            //System.out.println("SelectState: Selected element: " + clicked.getName());
        } else {
            selectedElements.clear();
            draggedElement = null;
            selectionRect = new Rectangle(pressX, pressY, 0, 0);
            //System.out.println("SelectState: No element clicked, starting marquee selection");
        }

        slide.notifyObservers(TreeUpdateType.NODE_UPDATED);
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        Point scaledCoords = slideView.getScaledMouseCoordinates(e);
        int mouseX = scaledCoords.x;
        int mouseY = scaledCoords.y;

        if (selectionRect != null) {
            int x = Math.min(pressX, mouseX);
            int y = Math.min(pressY, mouseY);
            int w = Math.abs(mouseX - pressX);
            int h = Math.abs(mouseY - pressY);

            selectionRect.setBounds(x, y, w, h);

            selectedElements.clear();
            for (GraffNode node : slide.getChildren()) {
                if (node instanceof Element el) {
                    if (selectionRect.intersects(el.getBounds()))
                        selectedElements.add(el);
                }
            }

            slide.notifyObservers(TreeUpdateType.NODE_UPDATED);
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        draggedElement = null;
        selectionRect = null;
    }

    @Override
    public String getStateName() {
        return "Select Mode";
    }
}