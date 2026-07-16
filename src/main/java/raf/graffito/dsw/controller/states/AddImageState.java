package raf.graffito.dsw.controller.states;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.controller.CommandHistory;
import raf.graffito.dsw.controller.commands.AddImageCommand;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.ImageElement;
import raf.graffito.dsw.model.elements.proxy.ImageLoader;
import raf.graffito.dsw.model.elements.proxy.ImageProxy;
import raf.graffito.dsw.model.message.MessageType;
import raf.graffito.dsw.view.MainFrame;
import raf.graffito.dsw.view.SlideView;
import raf.graffito.dsw.view.ThumbnailListPanel;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.io.File;

@Setter
@Getter
public class AddImageState implements State {
    private ImageLoader selectedImage;  // Currently selected from thumbnail list
    private Slide slide;
    private SlideView slideView;
    private CommandHistory commandHistory;
    private File selectedFile;
    private ThumbnailListPanel thumbnailListPanel;

    public AddImageState() {
        // Initialize thumbnail list panel
        this.thumbnailListPanel = new ThumbnailListPanel();
    }

    /**
     * Opens file chooser and adds selected image(s) to thumbnail list
     */
    public void selectAndLoadImages() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter(
                "Images", "jpg", "png", "gif", "jpeg"));
        fileChooser.setMultiSelectionEnabled(true);

        if (fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            File[] selectedFiles = fileChooser.getSelectedFiles();
            for (File file : selectedFiles) {
                addImageToThumbnailList(file);
            }
        }
    }

    /**
     * Adds a single image file to the thumbnail list
     */
    public void addImageToThumbnailList(File imageFile) {
        try {
            if (!isValidImageFile(imageFile)) {
                ApplicationFramework.getInstance().getMessageGenerator()
                        .generateMessage("Neispravan format slike: " + imageFile.getName(), MessageType.ERROR);
                return;
            }

            thumbnailListPanel.addThumbnail(imageFile);

            ApplicationFramework.getInstance().getMessageGenerator()
                    .generateMessage("Slika učitana: " + imageFile.getName(), MessageType.INFO);

        } catch (Exception ex) {
            ApplicationFramework.getInstance().getMessageGenerator()
                    .generateMessage("Greška pri učitavanju slike! " + ex.getMessage(), MessageType.ERROR);
        }
    }

    private boolean isValidImageFile(File file) {
        String name = file.getName().toLowerCase();
        return name.endsWith(".jpg") || name.endsWith(".jpeg") ||
                name.endsWith(".png") || name.endsWith(".gif");
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (thumbnailListPanel.getSelectedImageProxy() == null) {
            ApplicationFramework.getInstance().getMessageGenerator()
                    .generateMessage("Prvo izaberite sliku iz liste!", MessageType.ERROR);
            return;
        }

        if (!slide.hasEnoughSpace()) {
            ApplicationFramework.getInstance().getMessageGenerator()
                    .generateMessage("Nema dovoljno prostora na slajdu!", MessageType.ERROR);
            return;
        }

        Point scaledCoords = slideView.getScaledMouseCoordinates(e);

        ImageLoader selectedImageProxy = thumbnailListPanel.getSelectedImageProxy();
        File selectedImageFile = thumbnailListPanel.getSelectedImageFile();

        int maxWidth = slide.getWidth() / 2;
        int maxHeight = slide.getHeight() / 2;

        int width = selectedImageProxy.getWidth();
        int height = selectedImageProxy.getHeight();

        if (width > maxWidth || height > maxHeight) {
            double scale = Math.min(
                    (double) maxWidth / width,
                    (double) maxHeight / height
            );
            width = (int) (width * scale);
            height = (int) (height * scale);
        }

        ImageElement imageElement = new ImageElement(
                "Image_" + System.currentTimeMillis(),
                scaledCoords.x, scaledCoords.y, width, height, selectedImageFile
        );

        AddImageCommand command = new AddImageCommand(slide, imageElement);
        commandHistory.executeCommand(command);

        Project currentProject = ApplicationFramework.getInstance().getActionManager().getSaveAction().getProject();
        if (currentProject != null) {
            currentProject.setChanged(true);
        }
    }

    @Override
    public String getStateName() {
        return "Add Image Mode";
    }

}