package raf.graffito.dsw.controller.commands;

import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.util.TreeUpdateType;
import raf.graffito.dsw.view.MainFrame;

import java.util.ArrayList;
import java.util.List;

public class DeleteElementCommand implements Command {
    private Slide slide;
    private List<Element> deletedElements;

    public DeleteElementCommand(Slide slide, List<Element> elements) {
        this.slide = slide;
        this.deletedElements = new ArrayList<>(elements);
    }

    @Override
    public void execute() {
        for (Element element : deletedElements) {
            slide.removeChild(element);
        }
        slide.notifyObservers(TreeUpdateType.NODE_REMOVED);
        for(Element element : deletedElements) {
            MainFrame.getInstance().getGraffTree().removeElement(element, slide);
        }
    }

    @Override
    public void undo() {
        for (Element element : deletedElements) {
            slide.addChild(element);
        }
        slide.notifyObservers(TreeUpdateType.NODE_ADDED);
    }
}