package raf.graffito.dsw.controller.mediator;

import lombok.Getter;
import raf.graffito.dsw.view.MainFrame;

import javax.swing.*;
import java.awt.*;

@Getter
public class WindowModeManager {
    public enum WindowMode {
        NORMAL(1.0),
        FULLSCREEN(1.0),
        SMALL(0.5);

        private final double scale;

        WindowMode(double scale) {
            this.scale = scale;
        }

        public double getScale() {
            return scale;
        }
    }

    private WindowMode currentMode = WindowMode.NORMAL;
    private Dimension normalSize;
    private MainFrame mainFrame;

    public WindowModeManager(MainFrame mainFrame, Dimension normalSize) {
        this.mainFrame = mainFrame;
        this.normalSize = normalSize;
    }

    public void setWindowMode(WindowMode mode) {
        this.currentMode = mode;
        applyMode();
    }

    private void applyMode() {
        switch (currentMode) {
            case NORMAL:
                mainFrame.setExtendedState(JFrame.NORMAL);
                mainFrame.setSize(normalSize);
                mainFrame.setLocationRelativeTo(null);
                break;
            case FULLSCREEN:
                mainFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
                break;
            case SMALL:
                Dimension smallSize = new Dimension(
                        (int) (normalSize.width * 0.5),
                        (int) (normalSize.height * 0.5)
                );
                mainFrame.setExtendedState(JFrame.NORMAL);
                mainFrame.setSize(smallSize);
                mainFrame.setLocationRelativeTo(null);
                break;
        }

        // Notify SlideView to recalculate scaling
        mainFrame.getSlideView().repaint();
    }

    public double getScale() {
        return currentMode.getScale();
    }
}