package raf.graffito.dsw.controller.states;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.controller.CommandHistory;
import raf.graffito.dsw.controller.commands.DeleteElementCommand;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.model.message.MessageType;
import raf.graffito.dsw.view.MainFrame;
import raf.graffito.dsw.view.SlideView;

import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class DeleteState implements State{
    private Slide slide;
    private StateManager stateManager;
    private SlideView slideView;
    private CommandHistory commandHistory;

    public DeleteState(StateManager stateManager) {
        this.stateManager = stateManager;
    }

    @Override
    public void setSlide(Slide slide) {
        this.slide = slide;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        SelectState selectState = stateManager.getSelectState();

        if (selectState.getSelectedElements().isEmpty()) {
            ApplicationFramework.getInstance().getMessageGenerator()
                    .generateMessage("Please choose an object to delete", MessageType.ERROR);
            return;
        }

        List<Element> elementsToDelete = new ArrayList<>(selectState.getSelectedElements());

        DeleteElementCommand command = new DeleteElementCommand(slide, elementsToDelete);
        commandHistory.executeCommand(command);

        for (Element element : elementsToDelete) {
            MainFrame.getInstance().getGraffTree().removeElement(element, slide);
        }

        selectState.getSelectedElements().clear();
        Project currentProject = ApplicationFramework.getInstance().getActionManager().getSaveAction().getProject();
        if(currentProject != null) currentProject.setChanged(true);
    }

    @Override
    public String getStateName() {
        return "Delete mode";
    }
}