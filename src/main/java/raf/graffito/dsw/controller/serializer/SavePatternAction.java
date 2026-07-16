package raf.graffito.dsw.controller.serializer;

import raf.graffito.dsw.controller.AbstractGraffAction;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.message.MessageType;
import raf.graffito.dsw.view.MainFrame;
import raf.graffito.dsw.view.tree.GraffTreeItem;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class SavePatternAction extends AbstractGraffAction {
    private final Serializer serializer;
    private Project project;

    public SavePatternAction() {
        putValue(NAME, "Save project as pattern");
        serializer = new JacksonSerializer();
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        GraffTreeItem selected = MainFrame.getInstance().getGraffTree().getSelectedItem();
        if(selected.getGraffNode() instanceof Project) {
            project = (Project) selected.getGraffNode();
            File templatesDir = new File("src/main/resources/templates");
            File file = new File(templatesDir, project.getName() + ".json");
            serializer.saveProject(project, file);
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Project saved as template", MessageType.INFO);
        }
    }
}
