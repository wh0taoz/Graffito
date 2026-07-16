package raf.graffito.dsw.controller;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.controller.elementactions.*;
import raf.graffito.dsw.controller.serializer.*;
import raf.graffito.dsw.view.AboutUsDialog;

@Getter
@Setter
public class ActionManager {

    //MyToolBar
    private ExitAction exitAction;
    private AboutUsAction aboutUsAction;
    private AddNodeAction addNodeAction;
    private DeleteNodeAction deleteNodeAction;
    private EditNodeAction editNodeAction;

    //EastToolBar
    private AddImageAction addImageAction;
    private AddLogoAction addLogoAction;
    private AddTextAction addTextAction;
    private DeleteAction deleteAction;
    private SelectAction selectAction;
    private ZoomAction zoomAction;
    private ResizeAction resizeAction;
    private MoveAction moveAction;
    private RotateLeftAction rotateLeftAction;
    private RotateRightAction rotateRightAction;
    private RedoAction redoAction;
    private UndoAction undoAction;

    //Serializer
    private SaveAction saveAction;
    private SaveAsAction saveAsAction;
    private OpenProjectAction openProjectAction;
    private SavePatternAction savePatternAction;
    private OpenPatternAction openPatternAction;
    private ChangeStrategyAction changeStrategyAction;

    public ActionManager() {
        exitAction = new ExitAction();
        aboutUsAction = new AboutUsAction();
        addNodeAction = new AddNodeAction();
        deleteNodeAction = new DeleteNodeAction();
        editNodeAction = new EditNodeAction();

        addImageAction = new AddImageAction();
        addLogoAction = new AddLogoAction();
        addTextAction = new AddTextAction();
        deleteAction = new DeleteAction();
        selectAction = new SelectAction();
        zoomAction = new ZoomAction();
        resizeAction = new ResizeAction();
        moveAction = new MoveAction();
        rotateLeftAction = new RotateLeftAction();
        rotateRightAction = new RotateRightAction();

        redoAction = new RedoAction();
        undoAction = new UndoAction();

        saveAction = new SaveAction();
        saveAsAction = new SaveAsAction();
        openProjectAction = new OpenProjectAction();
        savePatternAction = new SavePatternAction();
        openPatternAction = new OpenPatternAction();
        changeStrategyAction = new ChangeStrategyAction();
    }

}
