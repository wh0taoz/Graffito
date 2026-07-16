package raf.graffito.dsw.controller.commands;

import raf.graffito.dsw.model.elements.Element;

import java.util.ArrayList;
import java.util.List;

public class RotateElementCommand implements Command {
    private List<Element> elements;
    private List<Double> originalAngles;
    private double rotationDelta;

    public RotateElementCommand(List<Element> elements, double rotationDelta) {
        this.elements = new ArrayList<>(elements);
        this.originalAngles = new ArrayList<>();
        this.rotationDelta = rotationDelta;

        for (Element element : elements) {
            this.originalAngles.add(element.getRotationAngle());
        }
    }

    @Override
    public void execute() {
        for (Element element : elements) {
            element.setRotationAngle(element.getRotationAngle() + rotationDelta);

            // Swap dimensions for 90 degree rotations
            if (Math.abs(Math.abs(rotationDelta) - Math.PI/2) < 0.01 ||
                    Math.abs(Math.abs(rotationDelta) - 3*Math.PI/2) < 0.01) {
                int temp = element.getWidth();
                element.setWidth(element.getHeight());
                element.setHeight(temp);
            }
        }
    }

    @Override
    public void undo() {
        for (int i = 0; i < elements.size(); i++) {
            elements.get(i).setRotationAngle(originalAngles.get(i));

            // Swap back for 90 degree rotations
            if (Math.abs(Math.abs(rotationDelta) - Math.PI/2) < 0.01 ||
                    Math.abs(Math.abs(rotationDelta) - 3*Math.PI/2) < 0.01) {
                int temp = elements.get(i).getWidth();
                elements.get(i).setWidth(elements.get(i).getHeight());
                elements.get(i).setHeight(temp);
            }
        }
    }
}