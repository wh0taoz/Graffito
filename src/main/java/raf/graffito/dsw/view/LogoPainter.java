package raf.graffito.dsw.view;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.model.elements.LogoElement;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Path2D;
import java.util.List;
@Getter
@Setter
public class LogoPainter {

    private LogoElement logo;

    public void paint(Graphics2D g, Slide slide) {
        logo = new LogoElement("Logo_" + System.currentTimeMillis(),
                slide.getHeight()/2, slide.getWidth()/2);
        AffineTransform old = g.getTransform();

        // Translacija na poziciju elementa
        g.translate(logo.getX(), logo.getY());

        // Skaliranje prema dimenzijama (ako želiš)
        double scaleX = logo.getWidth() / 100.0;
        double scaleY = logo.getHeight() / 100.0;
        g.scale(scaleX, scaleY);

        // ---------- POČINJE CRTANJE TVOG LOGA ----------

        // 1) Neki apstraktni path
        Path2D path = new Path2D.Double();
        path.moveTo(10, 10);
        path.curveTo(30, 0, 70, 0, 90, 10);
        path.curveTo(110, 30, 60, 80, 50, 90);
        path.curveTo(40, 80, 0, 30, 10, 10);

        g.setColor(new Color(90, 150, 255));
        g.fill(path);

        // 2) Dodaj kontrastnu unutrašnju liniju
        g.setStroke(new BasicStroke(2));
        g.setColor(Color.WHITE);
        g.draw(path);

        // 3) Dodaj mali simbol — krug na sredini
        g.setColor(new Color(255, 120, 0));
        g.fillOval(40, 40, 20, 20);

        // ---------- KRAJ CRTANJA TVOG LOGA ----------

        g.setTransform(old);

    }
/*
    private void drawLogo(Graphics2D g2d, LogoElement logo) {
        List<Point> pts = logo.getPath();
        if (pts == null || pts.size() < 2) return;

        // sačuvaj transformaciju
        AffineTransform old = g2d.getTransform();

        // ako želiš da podržiš rotaciju/scale/translate modela:
        g2d.translate(logo.getX(), logo.getY());
        g2d.rotate(logo.getRotationAngle());
        g2d.scale(logo.getScale(), logo.getScale());

        // crtanje brush linija
        g2d.setStroke(new BasicStroke(3));   // debljina četkice
        g2d.setColor(Color.BLACK);

        for (int i = 0; i < pts.size() - 1; i++) {
            Point p1 = pts.get(i);
            Point p2 = pts.get(i + 1);
            g2d.drawLine(p1.x - logo.getX(), p1.y - logo.getY(), p2.x - logo.getX(), p2.y - logo.getY());
        }

        // vrati transformaciju
        g2d.setTransform(old);
    }

 */
    /*
    public void paint(Graphics2D g2d, Slide slide) {
        for (GraffNode e : slide.getChildren()) {
            if (e instanceof LogoElement logo) {
                drawLogo(g2d, logo);
            }
        }
    }

    private void drawLogo(Graphics2D g2d, LogoElement logo) {
        AffineTransform old = g2d.getTransform();

        g2d.translate(logo.getX(), logo.getY());
        g2d.rotate(logo.getRotationAngle());
        g2d.scale(logo.getScale(), logo.getScale());

        g2d.setColor(Color.BLUE);
        g2d.fillRect(0, 0, logo.getWidth(), logo.getHeight());

        g2d.setTransform(old);
    }

     */
}
