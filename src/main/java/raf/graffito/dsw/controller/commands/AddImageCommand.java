package raf.graffito.dsw.controller.commands;

import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.util.TreeUpdateType;
import raf.graffito.dsw.view.MainFrame;

public class AddImageCommand implements Command {
    private Slide slide;
    private Element element;

    public AddImageCommand(Slide slide, Element element) {
        this.slide = slide;
        this.element = element;
    }

    @Override
    public void execute() {
        slide.addChild(element);
        slide.notifyObservers(TreeUpdateType.NODE_ADDED);
        MainFrame.getInstance().getGraffTree().createElement(element, slide);
    }

    @Override
    public void undo() {
        slide.removeChild(element);
        slide.notifyObservers(TreeUpdateType.NODE_REMOVED);
        MainFrame.getInstance().getGraffTree().removeElement(element, slide);
    }
}