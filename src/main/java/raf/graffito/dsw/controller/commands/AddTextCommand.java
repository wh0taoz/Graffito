package raf.graffito.dsw.controller.commands;

import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.TextElement;
import raf.graffito.dsw.util.TreeUpdateType;
import raf.graffito.dsw.view.MainFrame;

public class AddTextCommand implements Command {
    private Slide slide;
    private TextElement textElement;

    public AddTextCommand(Slide slide, TextElement textElement) {
        this.slide = slide;
        this.textElement = textElement;
    }

    @Override
    public void execute() {
        slide.addChild(textElement);
        slide.notifyObservers(TreeUpdateType.NODE_ADDED);
        MainFrame.getInstance().getGraffTree().createElement(textElement, slide);
    }

    @Override
    public void undo() {
        slide.removeChild(textElement);
        slide.notifyObservers(TreeUpdateType.NODE_REMOVED);
        MainFrame.getInstance().getGraffTree().removeElement(textElement, slide);
    }
}