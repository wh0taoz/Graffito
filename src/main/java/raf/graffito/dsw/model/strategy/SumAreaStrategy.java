package raf.graffito.dsw.model.strategy;

import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.Element;

public class SumAreaStrategy implements SpaceCheckStrategy {

    @Override
    public boolean hasEnoughSpace(Slide slide) {
        double slideArea = slide.getWidth() * slide.getHeight();
        double usedArea = 0;

        for (GraffNode child : slide.getChildren()) {
            if (child instanceof Element element) {
                usedArea += element.getWidth() * element.getHeight();
            }
        }

        double freeArea = slideArea - usedArea;
        return freeArea >= 0.2 * slideArea;
    }
}
