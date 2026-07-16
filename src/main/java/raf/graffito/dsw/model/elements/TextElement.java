package raf.graffito.dsw.model.elements;

import lombok.Getter;
import lombok.Setter;

import java.awt.*;
import java.awt.geom.AffineTransform;

@Getter
@Setter
public class TextElement extends Element{

    private String text;

    //za Jackson
    public TextElement(){
        super("",0,0,0,0);
    }

    public TextElement(String name, int x, int y, int width, int height, String text) {
        super(name, x, y, width, height);
        this.text = text;
    }

    @Override
    public TextElement clone() {
        TextElement copy = new TextElement(this.getName(), this.getX(), this.getY(), this.getWidth(), this.getHeight(), this.text);
        return copy;
    }
}