package raf.graffito.dsw.model.elements.proxy;

import java.awt.image.BufferedImage;

public interface ImageLoader {

    BufferedImage getImage();

    int getWidth();

    int getHeight();

    boolean isLoaded();
}