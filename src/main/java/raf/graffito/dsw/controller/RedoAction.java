package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.view.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class RedoAction extends AbstractGraffAction {
    public RedoAction() {
        putValue(NAME, "Redo");
        putValue(SHORT_DESCRIPTION, "Redo last action");
        putValue(SMALL_ICON, loadIcon("/images/redoimg.png"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ApplicationFramework.getInstance().getCommandHistory().redo();
        MainFrame.getInstance().getSlideView().repaint();
    }
}