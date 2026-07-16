package raf.graffito.dsw.view;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.model.elements.proxy.ImageProxy;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

@Getter
@Setter
public class ImageThumbnail extends JPanel {
    private static final int THUMBNAIL_WIDTH = 80;
    private static final int THUMBNAIL_HEIGHT = 80;
    private static final int BORDER_WIDTH = 2;

    private ImageProxy imageProxy;
    private File imageFile;
    private BufferedImage thumbnailImage;
    private boolean isSelected = false;

    public ImageThumbnail(File imageFile) {
        this.imageFile = imageFile;
        setPreferredSize(new Dimension(THUMBNAIL_WIDTH + BORDER_WIDTH * 2, THUMBNAIL_HEIGHT + BORDER_WIDTH * 2));
        setMinimumSize(getPreferredSize());

        try {
            this.imageProxy = new ImageProxy(imageFile);
            loadThumbnail();
        } catch (Exception e) {
            System.err.println("Failed to create thumbnail: " + e.getMessage());
        }
    }

    private void loadThumbnail() {
        if (imageProxy == null) return;

        SwingWorker<BufferedImage, Void> worker = new SwingWorker<BufferedImage, Void>() {
            @Override
            protected BufferedImage doInBackground() throws Exception {
                BufferedImage fullImage = imageProxy.getImage();
                if (fullImage == null) return null;

                return scaleThumbnail(fullImage);
            }

            @Override
            protected void done() {
                try {
                    thumbnailImage = get();
                    repaint();
                } catch (Exception e) {
                    System.err.println("Error loading thumbnail: " + e.getMessage());
                }
            }
        };

        worker.execute();
    }

    private BufferedImage scaleThumbnail(BufferedImage original) {
        int origWidth = original.getWidth();
        int origHeight = original.getHeight();

        double scaleX = (double) THUMBNAIL_WIDTH / origWidth;
        double scaleY = (double) THUMBNAIL_HEIGHT / origHeight;
        double scale = Math.min(scaleX, scaleY);

        int newWidth = (int) (origWidth * scale);
        int newHeight = (int) (origHeight * scale);

        BufferedImage scaled = new BufferedImage(newWidth, newHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2 = scaled.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g2.drawImage(original, 0, 0, newWidth, newHeight, null);
        g2.dispose();

        return scaled;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw border
        if (isSelected) {
            g2.setColor(new Color(0, 102, 204)); // Blue for selected
            g2.setStroke(new BasicStroke(BORDER_WIDTH));
            g2.drawRect(BORDER_WIDTH / 2, BORDER_WIDTH / 2,
                    THUMBNAIL_WIDTH + BORDER_WIDTH, THUMBNAIL_HEIGHT + BORDER_WIDTH);
        } else {
            g2.setColor(Color.LIGHT_GRAY);
            g2.setStroke(new BasicStroke(BORDER_WIDTH));
            g2.drawRect(BORDER_WIDTH / 2, BORDER_WIDTH / 2,
                    THUMBNAIL_WIDTH + BORDER_WIDTH, THUMBNAIL_HEIGHT + BORDER_WIDTH);
        }

        // Draw thumbnail image centered
        if (thumbnailImage != null) {
            int imgX = BORDER_WIDTH + (THUMBNAIL_WIDTH - thumbnailImage.getWidth()) / 2;
            int imgY = BORDER_WIDTH + (THUMBNAIL_HEIGHT - thumbnailImage.getHeight()) / 2;
            g2.drawImage(thumbnailImage, imgX, imgY, null);
        } else {
            // Placeholder while loading
            g2.setColor(Color.GRAY);
            g2.fillRect(BORDER_WIDTH, BORDER_WIDTH, THUMBNAIL_WIDTH, THUMBNAIL_HEIGHT);
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.PLAIN, 10));
            g2.drawString("Loading...", BORDER_WIDTH + 20, BORDER_WIDTH + THUMBNAIL_HEIGHT / 2);
        }
    }
}