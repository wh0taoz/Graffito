package raf.graffito.dsw.view.renderer;

import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.*;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

public class SlideRenderer {
    private final List<ElementRenderer<?>> renderers = new ArrayList<>();

    public SlideRenderer() {
        renderers.add(new ImageElementRenderer());
        renderers.add(new TextElementRenderer());
        renderers.add(new LogoElementRenderer());
    }

    public void render(Graphics2D g, Slide slide) {
        for (GraffNode child : slide.getChildren()) {
            if (child instanceof Element element) {
                renderElement(g, element);
            }
        }
    }

    @SuppressWarnings("unchecked")
    private void renderElement(Graphics2D g, Element element) {
        for (ElementRenderer renderer : renderers) {
            if (renderer.canRender(element)) {
                renderer.render(g, element);
                break;
            }
        }
    }
}

