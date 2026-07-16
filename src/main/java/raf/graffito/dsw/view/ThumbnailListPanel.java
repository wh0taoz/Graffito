package raf.graffito.dsw.view;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.model.elements.proxy.ImageProxy;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ThumbnailListPanel extends JPanel {
    private static final int LIST_WIDTH = 120;
    private static final int LIST_HEIGHT = 400;

    private JPanel thumbnailContainer;
    private JScrollPane scrollPane;
    private List<ImageThumbnail> thumbnails;
    private ImageThumbnail selectedThumbnail;

    public ThumbnailListPanel() {
        this.thumbnails = new ArrayList<>();
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(150, 500));  // CHANGED: wider and taller
        setMinimumSize(new Dimension(150, 300));     // ADD THIS LINE

        // Create container for thumbnails with flow layout
        thumbnailContainer = new JPanel();
        thumbnailContainer.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
        thumbnailContainer.setBackground(Color.WHITE);

        // Create scroll pane
        scrollPane = new JScrollPane(thumbnailContainer);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        // Add border with title
        setBorder(BorderFactory.createTitledBorder("Učitane Slike"));
        add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Adds an image file to the thumbnail list
     * @param imageFile the image file to add
     * @return the created thumbnail
     */
    public ImageThumbnail addThumbnail(File imageFile) {
        try {
            ImageThumbnail thumbnail = new ImageThumbnail(imageFile);

            // Add click listener to select thumbnail
            thumbnail.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    selectThumbnail(thumbnail);
                }
            });

            thumbnails.add(thumbnail);
            thumbnailContainer.add(thumbnail);
            thumbnailContainer.revalidate();
            thumbnailContainer.repaint();

            return thumbnail;
        } catch (Exception e) {
            System.err.println("Error adding thumbnail: " + e.getMessage());
            return null;
        }
    }

    /**
     * Selects a thumbnail and deselects others
     */
    private void selectThumbnail(ImageThumbnail thumbnail) {
        if (selectedThumbnail != null) {
            selectedThumbnail.setSelected(false);
        }
        selectedThumbnail = thumbnail;
        selectedThumbnail.setSelected(true);
    }

    /**
     * Gets the ImageProxy of the selected thumbnail
     */
    public ImageProxy getSelectedImageProxy() {
        return selectedThumbnail != null ? selectedThumbnail.getImageProxy() : null;
    }

    /**
     * Gets the File of the selected thumbnail
     */
    public File getSelectedImageFile() {
        return selectedThumbnail != null ? selectedThumbnail.getImageFile() : null;
    }

    /**
     * Clears all thumbnails from the list
     */
    public void clearThumbnails() {
        thumbnailContainer.removeAll();
        thumbnails.clear();
        selectedThumbnail = null;
        thumbnailContainer.revalidate();
        thumbnailContainer.repaint();
    }

    /**
     * Gets all thumbnails
     */
    public List<ImageThumbnail> getAllThumbnails() {
        return new ArrayList<>(thumbnails);
    }

    /**
     * Removes a thumbnail from the list
     */
    public void removeThumbnail(ImageThumbnail thumbnail) {
        thumbnails.remove(thumbnail);
        thumbnailContainer.remove(thumbnail);
        if (selectedThumbnail == thumbnail) {
            selectedThumbnail = null;
        }
        thumbnailContainer.revalidate();
        thumbnailContainer.repaint();
    }
}