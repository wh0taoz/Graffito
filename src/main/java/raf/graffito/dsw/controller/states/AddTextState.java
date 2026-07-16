package raf.graffito.dsw.controller.states;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.controller.CommandHistory;
import raf.graffito.dsw.controller.commands.AddTextCommand;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.TextElement;
import raf.graffito.dsw.model.message.MessageType;
import raf.graffito.dsw.view.MainFrame;
import raf.graffito.dsw.view.SlideView;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;

@Setter
@Getter
public class AddTextState implements State{
    private Slide slide;
    private SlideView slideView;
    private CommandHistory commandHistory;

    @Override
    public void mouseClicked(MouseEvent e) {
        if(!slide.hasEnoughSpace()){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Not enough space on the slide!", MessageType.ERROR);
            return;
        }
        String userText = JOptionPane.showInputDialog(null,
                "Unesite tekst:",
                "Dodavanje teksta",
                JOptionPane.PLAIN_MESSAGE);

        if (userText != null && !userText.isEmpty()) {
            Point scaledCoords = slideView.getScaledMouseCoordinates(e);

            TextElement text = new TextElement(
                    "Text_" + System.currentTimeMillis(),
                    scaledCoords.x, scaledCoords.y,
                    120, 40,
                    userText
            );

            AddTextCommand command = new AddTextCommand(slide, text);
            commandHistory.executeCommand(command);
            Project currentProject = ApplicationFramework.getInstance().getActionManager().getSaveAction().getProject();
            if(currentProject != null) currentProject.setChanged(true);
        }
    }

    @Override
    public String getStateName() {
        return "Add Text Mode";
    }
}