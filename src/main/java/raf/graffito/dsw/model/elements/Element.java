package raf.graffito.dsw.model.elements;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.model.GraffNodeLeaf;

import java.awt.*;

@Getter
@Setter

public abstract class Element extends GraffNodeLeaf implements Prototype<Element> {

    private int x, y, width, height; // x,y lokacija (koordinate); width,heigth dimenzije
    private double rotationAngle = 0; //rotacija u radijanima

    public Element(String name, int x, int y, int width, int height) {
        super(name);
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public abstract Element clone();

    public boolean contains(int px, int py) {
        return px >= x && px <= x + width &&
                py >= y && py <= y + height;
    }
    @JsonIgnore
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

}
