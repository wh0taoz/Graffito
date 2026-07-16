package raf.graffito.dsw.controller.commands;

import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.util.TreeUpdateType;

import java.util.ArrayList;
import java.util.List;

public class MoveElementCommand implements Command {
    private List<Element> elements;
    private List<Integer> originalXs;
    private List<Integer> originalYs;
    private int finalDx;
    private int finalDy;

    public MoveElementCommand(List<Element> elements, int dx, int dy) {
        this.elements = new ArrayList<>(elements);
        this.originalXs = new ArrayList<>();
        this.originalYs = new ArrayList<>();

        for (Element element : elements) {
            this.originalXs.add(element.getX() - dx);
            this.originalYs.add(element.getY() - dy);
        }

        this.finalDx = dx;
        this.finalDy = dy;
    }

    @Override
    public void execute() {
        for (Element element : elements) {
            element.setX(element.getX() + finalDx);
            element.setY(element.getY() + finalDy);
        }
    }

    @Override
    public void undo() {
        for (int i = 0; i < elements.size(); i++) {
            elements.get(i).setX(originalXs.get(i));
            elements.get(i).setY(originalYs.get(i));
        }
    }
}