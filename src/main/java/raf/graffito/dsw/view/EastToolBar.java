package raf.graffito.dsw.view;
import raf.graffito.dsw.core.ApplicationFramework;

import javax.swing.*;

public class EastToolBar extends JToolBar{

    public EastToolBar() {
        super(VERTICAL);
        setFloatable(false);

        this.add(ApplicationFramework.getInstance().getActionManager().getAddImageAction());
        this.add(ApplicationFramework.getInstance().getActionManager().getAddLogoAction());
        this.add(ApplicationFramework.getInstance().getActionManager().getAddTextAction());
        this.add(ApplicationFramework.getInstance().getActionManager().getDeleteAction());
        this.add(ApplicationFramework.getInstance().getActionManager().getSelectAction());
        this.add(ApplicationFramework.getInstance().getActionManager().getZoomAction());
        this.add(ApplicationFramework.getInstance().getActionManager().getResizeAction());
        this.add(ApplicationFramework.getInstance().getActionManager().getMoveAction());
        this.add(ApplicationFramework.getInstance().getActionManager().getRotateLeftAction());
        this.add(ApplicationFramework.getInstance().getActionManager().getRotateRightAction());
    }
}
