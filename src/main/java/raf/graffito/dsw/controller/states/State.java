package raf.graffito.dsw.controller.states;

import raf.graffito.dsw.model.Slide;

import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public interface State {
    default void mouseClicked(MouseEvent e){}
    default void mousePressed(MouseEvent e) {}
    default void mouseDragged(MouseEvent e) {}
    default void mouseReleased(MouseEvent e) {}
    default void mouseWheelMoved(MouseWheelEvent e) {}
    String getStateName();

    void setSlide(Slide slide);
}
