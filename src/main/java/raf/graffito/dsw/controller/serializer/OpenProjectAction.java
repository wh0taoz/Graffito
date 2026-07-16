package raf.graffito.dsw.controller.serializer;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.controller.AbstractGraffAction;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.message.MessageType;
import raf.graffito.dsw.view.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.io.File;

@Getter
@Setter
public class OpenProjectAction extends AbstractGraffAction {

    private final Serializer serializer;

    public OpenProjectAction() {
        putValue(NAME, "Open Project");
        putValue(SHORT_DESCRIPTION, "Opens a project from file");
        serializer = new JacksonSerializer();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new File("src/main/resources/jsonfiles"));

        if (chooser.showOpenDialog(MainFrame.getInstance())
                != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try {
            Project project = serializer.loadProject(chooser.getSelectedFile());
            project.setFile(chooser.getSelectedFile());
            project.setChanged(false);
            ApplicationFramework.getInstance().getRepository().getWorkspace().addChild(project);
            ApplicationFramework.getInstance().getGraffTree().reloadFromModel(project);
            System.out.println("Project loaded");
        } catch (Exception ex) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Error occured while loading project", MessageType.ERROR);
        }
    }
}
