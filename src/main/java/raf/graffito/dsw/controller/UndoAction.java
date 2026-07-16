package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.view.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class UndoAction extends AbstractGraffAction {
    public UndoAction() {
        putValue(NAME, "Undo");
        putValue(SHORT_DESCRIPTION, "Undo last action");
        putValue(SMALL_ICON, loadIcon("/images/undoimg.png"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ApplicationFramework.getInstance().getCommandHistory().undo();
        MainFrame.getInstance().getSlideView().repaint();
    }
}