package raf.graffito.dsw.view.renderer;

import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.model.elements.ImageElement;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

public class ImageElementRenderer implements ElementRenderer<ImageElement> {

    @Override
    public void render(Graphics2D g, ImageElement element) {
        if (element.getImageLoader() == null) return;

        BufferedImage img = element.getImageLoader().getImage();
        if (img == null) return;

        AffineTransform old = g.getTransform();

        double cx = element.getX() + element.getWidth() / 2.0;
        double cy = element.getY() + element.getHeight() / 2.0;

        g.rotate(element.getRotationAngle(), cx, cy);
        g.drawImage(img, element.getX(), element.getY(),
                element.getWidth(), element.getHeight(), null);

        g.setTransform(old);
    }

    @Override
    public boolean canRender(Element element) {
        return element instanceof ImageElement;
    }
}
