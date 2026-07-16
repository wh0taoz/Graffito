package raf.graffito.dsw.controller.states;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.controller.CommandHistory;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.view.SlideView;

import java.awt.event.MouseEvent;

@Setter
@Getter
public class StateManager {
    private State currentState;
    private AddImageState addImageState;
    private AddTextState addTextState;
    private AddLogoState addLogoState;
    private SelectState selectState;
    private DeleteState deleteState;
    private ResizeState resizeState;
    private ZoomState zoomState;
    private MoveState moveState;
    private Slide currentSlide;
    private SlideView currentSlideView;
    private CommandHistory commandHistory;

    public StateManager() {
        this.commandHistory = ApplicationFramework.getInstance().getCommandHistory();

        this.addImageState = new AddImageState();
        this.addTextState = new AddTextState();
        this.addLogoState = new AddLogoState();
        this.selectState = new SelectState();
        this.deleteState = new DeleteState(this);
        this.resizeState = new ResizeState(this);
        this.moveState = new MoveState(this);
        this.zoomState = new ZoomState();

        // Set CommandHistory on all states that need it
        addImageState.setCommandHistory(commandHistory);
        addTextState.setCommandHistory(commandHistory);
        addLogoState.setCommandHistory(commandHistory);
        deleteState.setCommandHistory(commandHistory);
        moveState.setCommandHistory(commandHistory);
        resizeState.setCommandHistory(commandHistory);

        this.currentState = selectState;
    }

    public void setAddImageState() {
        this.currentState = addImageState;
        addImageState.setSlideView(currentSlideView);
        currentState.setSlide(currentSlide);
    }

    public void setAddTextState() {
        this.currentState = addTextState;
        addTextState.setSlideView(currentSlideView);
        currentState.setSlide(currentSlide);
    }

    public void setAddLogoState() {
        this.currentState = addLogoState;
        addLogoState.setSlideView(currentSlideView);
        currentState.setSlide(currentSlide);
    }

    public void setSelectState() {
        this.currentState = selectState;
        selectState.setSlideView(currentSlideView);
        currentState.setSlide(currentSlide);
    }

    public void setDeleteState() {
        this.currentState = deleteState;
        deleteState.setSlideView(currentSlideView);
        currentState.setSlide(currentSlide);
    }

    public void setResizeState() {
        this.currentState = resizeState;
        resizeState.setSlideView(currentSlideView);
        currentState.setSlide(currentSlide);
    }

    public void setMoveState() {
        this.currentState = moveState;
        moveState.setSlideView(currentSlideView);
        currentState.setSlide(currentSlide);
    }

    public void setZoomState() {
        zoomState.setSlideView(currentSlideView);
        this.currentState = zoomState;
        currentState.setSlide(currentSlide);
    }

    public void mouseClicked(MouseEvent e) {
        if (currentState != null) {
            currentState.mouseClicked(e);
        }
    }

    public void setCurrentSlide(Slide slide) {
        this.currentSlide = slide;

        if (currentState != null)
            currentState.setSlide(slide);
    }

    public String getCurrentStateName() {
        return currentState != null ? currentState.getStateName() : "None";
    }
}