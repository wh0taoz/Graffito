package raf.graffito.dsw.view;

import raf.graffito.dsw.controller.ExitAction;
import raf.graffito.dsw.core.ApplicationFramework;

import javax.swing.*;
import java.awt.event.KeyEvent;

public class MyMenuBar extends JMenuBar {
    public MyMenuBar() {
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);
        ExitAction exitAction = new ExitAction();
        fileMenu.add(ApplicationFramework.getInstance().getActionManager().getExitAction());
        fileMenu.add(ApplicationFramework.getInstance().getActionManager().getAboutUsAction());
        fileMenu.add(ApplicationFramework.getInstance().getActionManager().getEditNodeAction());
        fileMenu.add(ApplicationFramework.getInstance().getActionManager().getAddNodeAction());
        fileMenu.add(ApplicationFramework.getInstance().getActionManager().getDeleteNodeAction());
        fileMenu.addSeparator();
        fileMenu.add(ApplicationFramework.getInstance().getActionManager().getSaveAction());
        fileMenu.add(ApplicationFramework.getInstance().getActionManager().getSaveAsAction());
        fileMenu.add(ApplicationFramework.getInstance().getActionManager().getOpenProjectAction());
        fileMenu.add(ApplicationFramework.getInstance().getActionManager().getChangeStrategyAction());
        fileMenu.addSeparator();
        fileMenu.add(ApplicationFramework.getInstance().getActionManager().getSavePatternAction());
        fileMenu.add(ApplicationFramework.getInstance().getActionManager().getOpenPatternAction());
        add(fileMenu);
        // NullpointerException se javlja ako se doda meni pre inicijalizacije ActionManager-a
    }
}
