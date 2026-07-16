package raf.graffito.dsw.model.elements.proxy;

import com.fasterxml.jackson.annotation.JsonIgnore;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.message.MessageType;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ImageProxy implements ImageLoader {
    private RealImage realImage;
    private File imageFile;
    private int width;
    private int height;

    //za Jackson
    public ImageProxy(){

    }
    public ImageProxy(File imageFile) throws IOException {
        this.imageFile = imageFile;

        // za citanje metapodataka
        try {
            RealImage temp = new RealImage(imageFile);
            this.width = temp.getWidth();
            this.height = temp.getHeight();
        } catch (IOException e) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Could not read image metadata.", MessageType.ERROR);
            throw e;
        }
    }

    //lazy loading ovde
    private void ensureImageLoaded() {
        if (realImage == null) {
            try {
                realImage = new RealImage(imageFile);
            } catch (IOException e) {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Failed to load image.", MessageType.ERROR);
            }
        }
    }
    @JsonIgnore
    @Override
    public BufferedImage getImage() {
        ensureImageLoaded();
        return realImage != null ? realImage.getImage() : null;
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public boolean isLoaded() {
        return realImage != null && realImage.isLoaded();
    }
}