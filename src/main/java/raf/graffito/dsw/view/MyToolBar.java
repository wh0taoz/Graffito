package raf.graffito.dsw.view;

import raf.graffito.dsw.core.ApplicationFramework;

import javax.swing.*;

public class MyToolBar extends JToolBar {
    public MyToolBar() {
        super(HORIZONTAL);
        setFloatable(false);
        WindowModePanel windowModePanel = new WindowModePanel(
                MainFrame.getInstance().getWindowModeMediator()
        );
        add(windowModePanel);

        addSeparator();

        this.add(ApplicationFramework.getInstance().getActionManager().getExitAction());
        this.add(ApplicationFramework.getInstance().getActionManager().getAboutUsAction());
        this.add(ApplicationFramework.getInstance().getActionManager().getEditNodeAction());
        this.add(ApplicationFramework.getInstance().getActionManager().getAddNodeAction());
        this.add(ApplicationFramework.getInstance().getActionManager().getDeleteNodeAction());

        addSeparator();

        this.add(ApplicationFramework.getInstance().getActionManager().getUndoAction());
        this.add(ApplicationFramework.getInstance().getActionManager().getRedoAction());




    }
}