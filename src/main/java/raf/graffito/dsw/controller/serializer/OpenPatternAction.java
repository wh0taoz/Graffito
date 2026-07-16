package raf.graffito.dsw.controller.serializer;

import raf.graffito.dsw.controller.AbstractGraffAction;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.message.MessageType;
import raf.graffito.dsw.view.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class OpenPatternAction extends AbstractGraffAction {
    private final Serializer serializer;
    private Project template;

    public OpenPatternAction() {
        putValue(NAME, "Load pattern");
        putValue(SHORT_DESCRIPTION, "Loads existing project pattern");
        serializer = new JacksonSerializer();
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new File("src/main/resources/templates"));

        if (chooser.showOpenDialog(MainFrame.getInstance())
                != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try {
            GraffNode selected = MainFrame.getInstance().getGraffTree().getSelectedItem().getGraffNode();
            if(!(selected instanceof Project)) {
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Please select a project to load a pattern into!", MessageType.ERROR);
                return;
            }else template = (Project)selected;
            template = serializer.loadProject(chooser.getSelectedFile());
            MainFrame.getInstance().getGraffTree().reloadFromPattern(template);
        }catch (Exception ex){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Error occured while loading pattern", MessageType.ERROR);
        }
    }
}
