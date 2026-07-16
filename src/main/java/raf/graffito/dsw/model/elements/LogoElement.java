package raf.graffito.dsw.model.elements;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class LogoElement extends Element{

    @JsonIgnore
    private List<Point> path = new ArrayList<>();
    private double scale = 1.0;

    //za Jackson
    public LogoElement() {
        super("",0,0,0,0);
    }
    public LogoElement(String name) {
        super(name, 0, 0, 0, 0);
    }

    public LogoElement(String name, int x, int y) {
        super(name, x, y, 0, 0);
    }

    @Override
    public LogoElement clone() {
        LogoElement copy = new LogoElement(this.getName(), this.getX(), this.getY());
        copy.scale = this.scale;
        copy.path = new ArrayList<>(this.path);
        copy.setWidth(this.getWidth());
        copy.setHeight(this.getHeight());
        return copy;
    }

    @Override
    public void setX(int x) {
        if (path.isEmpty()) {
            super.setX(x);
            return;
        }

        int dx = x - getX();
        for (Point p : path) {
            p.x += dx;
        }
        super.setX(x);
    }

    @Override
    public void setY(int y) {
        if (path.isEmpty()) {
            super.setY(y);
            return;
        }

        int dy = y - getY();
        for (Point p : path) {
            p.y += dy;
        }
        super.setY(y);
    }

    @Override
    public boolean contains(int x, int y) {
        if (path.isEmpty()) {
            return false;
        }

        if (path.size() == 1) {
            // Single point - use fixed size for star
            Point center = path.get(0);
            int starRadius = 60;
            return Math.abs(x - center.x) <= starRadius && Math.abs(y - center.y) <= starRadius;
        }

        // Multiple points - use bounding box
        int minX = path.stream().mapToInt(p -> p.x).min().orElse(0);
        int minY = path.stream().mapToInt(p -> p.y).min().orElse(0);
        int maxX = path.stream().mapToInt(p -> p.x).max().orElse(0);
        int maxY = path.stream().mapToInt(p -> p.y).max().orElse(0);

        return x >= minX && x <= maxX && y >= minY && y <= maxY;
    }
}