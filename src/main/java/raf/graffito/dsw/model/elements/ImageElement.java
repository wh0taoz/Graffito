package raf.graffito.dsw.model.elements;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.elements.proxy.ImageLoader;
import raf.graffito.dsw.model.elements.proxy.ImageProxy;
import raf.graffito.dsw.model.message.MessageType;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.File;

@Getter
@Setter
public class ImageElement extends Element {
    @JsonIgnore
    private ImageLoader imageLoader;  // Now uses ImageLoader proxy interface
    private File imageFile;

    //za Jackson
    public ImageElement() {
        super("",0,0,0,0);

    }
    public ImageElement(String name, int x, int y, int width, int height, File imageFile) {
        super(name, x, y, width, height);
        this.imageFile = imageFile.getAbsoluteFile();
        initImageLoader();
    }

    private void initImageLoader() {
        try {
            this.imageLoader = new ImageProxy(imageFile);
        } catch (Exception e) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Error loading image", MessageType.ERROR);
        }
    }

    @Override
    public ImageElement clone() {
        ImageElement copy = new ImageElement(
                this.name, super.getX(), super.getY(), super.getWidth(), super.getHeight(), imageFile
        );
        copy.setRotationAngle(this.getRotationAngle());
        return copy;
    }

    @Override
    public boolean contains(int px, int py) {
        if (Math.abs(getRotationAngle()) < 0.01) {
            // No rotation - use simple bounds check
            return super.contains(px, py);
        }

        // For rotated elements, check if point is in rotated bounds
        double cx = getX() + getWidth() / 2.0;
        double cy = getY() + getHeight() / 2.0;

        // Transform point to element's coordinate system
        double dx = px - cx;
        double dy = py - cy;
        double angle = -getRotationAngle();

        double rotatedX = dx * Math.cos(angle) - dy * Math.sin(angle);
        double rotatedY = dx * Math.sin(angle) + dy * Math.cos(angle);

        // Check against unrotated bounds
        return Math.abs(rotatedX) <= getWidth() / 2.0 &&
                Math.abs(rotatedY) <= getHeight() / 2.0;
    }
}