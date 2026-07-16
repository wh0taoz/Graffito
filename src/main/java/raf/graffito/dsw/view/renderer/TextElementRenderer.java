package raf.graffito.dsw.view.renderer;

import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.model.elements.TextElement;
import java.awt.*;
import java.awt.geom.AffineTransform;

public class TextElementRenderer implements ElementRenderer<TextElement> {

    @Override
    public void render(Graphics2D g, TextElement element) {
        AffineTransform old = g.getTransform();

        double cx = element.getX() + element.getWidth() / 2.0;
        double cy = element.getY() + element.getHeight() / 2.0;

        g.rotate(element.getRotationAngle(), cx, cy);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.PLAIN, 14));
        FontMetrics fm = g.getFontMetrics();

        g.drawString(element.getText(), element.getX() + 5,
                element.getY() + fm.getAscent() + 5);

        g.setTransform(old);
    }

    @Override
    public boolean canRender(Element element) {
        return element instanceof TextElement;
    }
}
