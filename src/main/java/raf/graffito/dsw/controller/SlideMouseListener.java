package raf.graffito.dsw.controller;

import raf.graffito.dsw.view.SlideView;

import java.awt.event.*;

public class SlideMouseListener implements MouseListener, MouseMotionListener, MouseWheelListener {
    private final SlideView slideView;

    public SlideMouseListener(SlideView slideView) {
        this.slideView = slideView;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        slideView.getStateManager().getCurrentState().mousePressed(e);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        slideView.getStateManager().getCurrentState().mouseReleased(e);
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    @Override
    public void mouseDragged(MouseEvent e) {
        slideView.getStateManager().getCurrentState().mouseDragged(e);
    }

    @Override
    public void mouseMoved(MouseEvent e) {

    }

    @Override
    public void mouseClicked(MouseEvent e) {
        slideView.getStateManager().getCurrentState().mouseClicked(e);
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        slideView.getStateManager().getCurrentState().mouseWheelMoved(e);
    }
}
