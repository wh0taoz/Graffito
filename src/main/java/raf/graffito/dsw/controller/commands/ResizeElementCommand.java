package raf.graffito.dsw.controller.commands;

import raf.graffito.dsw.model.elements.Element;

public class ResizeElementCommand implements Command {
    private Element element;
    private int originalX, originalY, originalWidth, originalHeight;
    private int newX, newY, newWidth, newHeight;

    public ResizeElementCommand(Element element,
                                int originalX, int originalY, int originalWidth, int originalHeight,
                                int newX, int newY, int newWidth, int newHeight) {
        this.element = element;
        this.originalX = originalX;
        this.originalY = originalY;
        this.originalWidth = originalWidth;
        this.originalHeight = originalHeight;
        this.newX = newX;
        this.newY = newY;
        this.newWidth = newWidth;
        this.newHeight = newHeight;
    }

    @Override
    public void execute() {
        element.setX(newX);
        element.setY(newY);
        element.setWidth(newWidth);
        element.setHeight(newHeight);
    }

    @Override
    public void undo() {
        element.setX(originalX);
        element.setY(originalY);
        element.setWidth(originalWidth);
        element.setHeight(originalHeight);
    }
}