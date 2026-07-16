package raf.graffito.dsw.view.renderer;

import raf.graffito.dsw.model.elements.Element;
import java.awt.Graphics2D;

public interface ElementRenderer<T extends Element> {
    void render(Graphics2D g, T element);
    boolean canRender(Element element);
}
