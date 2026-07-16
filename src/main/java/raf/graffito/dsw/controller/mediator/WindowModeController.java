package raf.graffito.dsw.controller.mediator;

public class WindowModeController implements WindowModeMediator {

    private WindowModeManager manager;

    public WindowModeController(WindowModeManager manager) {
        this.manager = manager;
    }

    @Override
    public void changeMode(WindowModeManager.WindowMode newMode) {
        manager.setWindowMode(newMode);
    }
}
