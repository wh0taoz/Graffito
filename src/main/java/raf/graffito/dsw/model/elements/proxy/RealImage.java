package raf.graffito.dsw.model.elements.proxy;

import com.fasterxml.jackson.annotation.JsonIgnore;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.message.MessageType;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class RealImage implements ImageLoader {
    private File imageFile;
    @JsonIgnore
    private BufferedImage image;

    private int width;
    private int height;
    private boolean isLoaded;

    //za Jackson
    public RealImage(){

    }
    public RealImage(File imageFile) throws IOException {
        this.imageFile = imageFile;
        this.isLoaded = false;

        // Read metadata quickly without loading full image
        readMetadata();
    }

    //samo ucitava dimenzije
    private void readMetadata() throws IOException {
        image = ImageIO.read(imageFile);
        if (image != null) {
            this.width = image.getWidth();
            this.height = image.getHeight();
        }
    }
    @JsonIgnore
    @Override
    public BufferedImage getImage() {
        // ako nije ucitano ucitaj sada (lazy loading)
        if (!isLoaded) {
            try {
                image = ImageIO.read(imageFile);
                isLoaded = true;
            } catch (IOException e) {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Failed to load image.", MessageType.ERROR);
                isLoaded = false;
            }
        }
        return image;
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
        return isLoaded;
    }
}