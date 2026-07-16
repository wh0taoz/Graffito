package raf.graffito.dsw.controller.commands;

import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.LogoElement;
import raf.graffito.dsw.util.TreeUpdateType;
import raf.graffito.dsw.view.MainFrame;

public class AddLogoCommand implements Command {
    private Slide slide;
    private LogoElement logo;

    public AddLogoCommand(Slide slide, LogoElement logo) {
        this.slide = slide;
        this.logo = logo;
    }

    @Override
    public void execute() {
        slide.addChild(logo);
        slide.notifyObservers(TreeUpdateType.NODE_ADDED);
        MainFrame.getInstance().getGraffTree().createElement(logo, slide);
    }

    @Override
    public void undo() {
        slide.removeChild(logo);
        slide.notifyObservers(TreeUpdateType.NODE_REMOVED);
        MainFrame.getInstance().getGraffTree().removeElement(logo, slide);
    }
}