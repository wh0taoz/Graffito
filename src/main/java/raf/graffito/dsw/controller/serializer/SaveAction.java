package raf.graffito.dsw.controller.serializer;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.controller.AbstractGraffAction;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.message.MessageType;
import raf.graffito.dsw.view.MainFrame;
import raf.graffito.dsw.view.tree.GraffTreeItem;

import java.awt.event.ActionEvent;
import java.io.IOException;

@Getter
@Setter
public class SaveAction extends AbstractGraffAction {

    private final Serializer serializer;
    private Project project;

    public SaveAction() {
        putValue(NAME, "Save project");
        putValue(SHORT_DESCRIPTION, "Saves project");
        serializer = new JacksonSerializer();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        GraffTreeItem selected = MainFrame.getInstance().getGraffTree().getSelectedItem();
        if(selected.getGraffNode() instanceof Project) {
            project = (Project) selected.getGraffNode();

            if(!project.isChanged()){
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage("No changes to save", MessageType.WARNING);
                return;
            }
            if(project.getFile() == null) {
                ApplicationFramework.getInstance().getActionManager().getSaveAsAction().actionPerformed(e);
                return;
            }
            try {
                serializer.saveProject(project, project.getFile());
                project.setChanged(false);
            } catch (Exception ex) {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Error saving project", MessageType.ERROR);
            }

        }else{
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Please select a project in the tree to save", MessageType.ERROR);
            return;
        }
    }
}
