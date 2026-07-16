package raf.graffito.dsw.view.renderer;

import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.model.elements.LogoElement;
import java.awt.*;
import java.awt.geom.AffineTransform;

public class LogoElementRenderer implements ElementRenderer<LogoElement> {

    @Override
    public void render(Graphics2D g, LogoElement element) {
        if (element.getPath().isEmpty()) return;

        AffineTransform old = g.getTransform();

        int cx, cy;
        if (element.getPath().size() == 1) {
            Point center = element.getPath().get(0);
            cx = center.x;
            cy = center.y;
        } else {
            cx = element.getX() + element.getWidth() / 2;
            cy = element.getY() + element.getHeight() / 2;
        }

        g.rotate(element.getRotationAngle(), cx, cy);
        drawStar(g, cx, cy);

        g.setTransform(old);
    }

    private void drawStar(Graphics2D g, int centerX, int centerY) {
        int outerRadius = 50;
        int innerRadius = 20;
        int points = 5;

        int[] xPoints = new int[points * 2];
        int[] yPoints = new int[points * 2];

        for (int i = 0; i < points * 2; i++) {
            double angle = Math.PI / 2 + (i * Math.PI / points);
            int radius = (i % 2 == 0) ? outerRadius : innerRadius;
            xPoints[i] = centerX + (int) (radius * Math.cos(angle));
            yPoints[i] = centerY - (int) (radius * Math.sin(angle));
        }

        g.setColor(new Color(255, 215, 0));
        g.fillPolygon(xPoints, yPoints, points * 2);

        g.setColor(new Color(200, 160, 0));
        g.setStroke(new BasicStroke(2));
        g.drawPolygon(xPoints, yPoints, points * 2);
    }

    @Override
    public boolean canRender(Element element) {
        return element instanceof LogoElement;
    }
}
