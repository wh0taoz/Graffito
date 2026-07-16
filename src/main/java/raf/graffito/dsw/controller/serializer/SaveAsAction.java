package raf.graffito.dsw.controller.serializer;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.controller.AbstractGraffAction;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.message.MessageType;
import raf.graffito.dsw.view.MainFrame;
import raf.graffito.dsw.view.tree.GraffTreeItem;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.io.File;

@Getter
@Setter
public class SaveAsAction extends AbstractGraffAction {

    private final Serializer serializer;
    private Project project;

    public SaveAsAction() {
        putValue(NAME, "Save As");
        putValue(SHORT_DESCRIPTION, "Select where to save project");
        serializer = new JacksonSerializer();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        GraffTreeItem selected = MainFrame.getInstance().getGraffTree().getSelectedItem();
        if(selected.getGraffNode() instanceof Project) {
            project = (Project) selected.getGraffNode();

            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Save Project As");
            if (fileChooser.showSaveDialog(MainFrame.getInstance())
                    != JFileChooser.APPROVE_OPTION) {
                return;
            }
            File file = fileChooser.getSelectedFile();
            if (!file.getName().endsWith(".json")) {
                file = new File(file.getAbsolutePath() + ".json");
            }
            try {
                serializer.saveProject(project, file);
                project.setFile(file);
                project.setChanged(false);
            } catch (Exception ex) {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Error occured while saving a file", MessageType.ERROR);
            }
        }
    }
}
