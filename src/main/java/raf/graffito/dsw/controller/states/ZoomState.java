package raf.graffito.dsw.controller.states;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.util.TreeUpdateType;
import raf.graffito.dsw.view.SlideView;

import java.awt.event.MouseWheelEvent;
import java.awt.geom.AffineTransform;

@Getter
@Setter
public class ZoomState implements State {
    private Slide slide;
    private SlideView slideView;
    private double scaleFactor = 1.0;
    private static final double MAX_ZOOM = 3.0;
    private static final double MIN_ZOOM = 0.5;
    private static final double ZOOM_INCREMENT = 0.1;

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        int rotation = e.getWheelRotation();

        if (rotation < 0 && scaleFactor < MAX_ZOOM) {
            scaleFactor += ZOOM_INCREMENT;
        } else if (rotation > 0 && scaleFactor > MIN_ZOOM) {
            scaleFactor -= ZOOM_INCREMENT;
        }

        // Create fresh transformation with absolute scale
        AffineTransform transform = new AffineTransform();
        transform.scale(scaleFactor, scaleFactor);
        slideView.setTransformation(transform);

        slideView.repaint();
        slide.notifyObservers(TreeUpdateType.NODE_UPDATED);
    }

    @Override
    public String getStateName() {
        return "Zoom mode";
    }
}