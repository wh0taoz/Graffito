package raf.graffito.dsw.view;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.controller.SlideMouseListener;
import raf.graffito.dsw.controller.states.SelectState;
import raf.graffito.dsw.controller.states.StateManager;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.util.TreeObserver;
import raf.graffito.dsw.util.TreeUpdateType;
import raf.graffito.dsw.view.renderer.SlideRenderer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.AffineTransform;

@Getter
public class SlideView extends JPanel implements TreeObserver {

    private Slide slide;
    private JLabel infoLabel;
    private StateManager stateManager;
    private LogoPainter logoPainter;
    private SlideMouseListener listener;
    @Setter
    private AffineTransform transformation = new AffineTransform();
    private SlideRenderer slideRenderer;

    public SlideView() {
        this.slideRenderer = new SlideRenderer();
        this.stateManager = new StateManager();
        this.logoPainter = new LogoPainter();

        infoLabel = new JLabel("No slide selected");

        setBackground(Color.WHITE);

        listener = new SlideMouseListener(this);

        addMouseListener(listener);
        addMouseMotionListener(listener);
        addMouseWheelListener(listener);
    }

    public void displaySlide(Slide newSlide) {
        if (slide != null) {
            slide.removeObserver(this);
        }

        this.slide = newSlide;

        stateManager.setCurrentSlide(slide);
        stateManager.setCurrentSlideView(this);

        if (slide != null) {
            slide.addObserver(this);
        } else {
            infoLabel.setText("No slide selected");
        }

        repaint();
    }

    private void updateLabel() {
        if (slide == null) return;
        String modeName = stateManager.getCurrentStateName();
        infoLabel.setText("Slide: " + slide.getName() + " | Mode: " + modeName);
    }

    @Override
    public void update(GraffNode changedNode, TreeUpdateType updateType) {
        if (changedNode != slide) return;
        SwingUtilities.invokeLater(() -> {
            repaint();
        });
    }

    public void cleanup() {
        if (slide != null) {
            slide.removeObserver(this);
        }
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (slide != null) {
            // Calculate scale factor to fit slide into panel
            double scaleX = (double) getWidth() / slide.getWidth();
            double scaleY = (double) getHeight() / slide.getHeight();

            // Apply consistent scaling to graphics
            g2.scale(scaleX, scaleY);

            // Apply the zoom transformation
            g2.transform(transformation);

            // Paint everything in slide coordinates (1920×1080)
            //logoPainter.paint(g2, slide);
            slideRenderer.render(g2, slide);
            drawSelectionIndicators(g2);
        }
    }

    private void drawSelectionIndicators(Graphics2D g2) {
        SelectState selectState = stateManager.getSelectState();

        g2.setStroke(new BasicStroke(2));
        g2.setColor(Color.BLUE);

        for (Element element : selectState.getSelectedElements()) {
            AffineTransform old = g2.getTransform();

            // Apply rotation
            double cx = element.getX() + element.getWidth() / 2.0;
            double cy = element.getY() + element.getHeight() / 2.0;
            g2.rotate(element.getRotationAngle(), cx, cy);

            // Draw rectangle
            Rectangle bounds = element.getBounds();
            g2.drawRect(bounds.x, bounds.y, bounds.width, bounds.height);

            // Draw resize handles
            int handleSize = 6;
            g2.fillRect(bounds.x - handleSize / 2, bounds.y - handleSize / 2, handleSize, handleSize);
            g2.fillRect(bounds.x + bounds.width - handleSize / 2, bounds.y - handleSize / 2, handleSize, handleSize);
            g2.fillRect(bounds.x - handleSize / 2, bounds.y + bounds.height - handleSize / 2, handleSize, handleSize);
            g2.fillRect(bounds.x + bounds.width - handleSize / 2, bounds.y + bounds.height - handleSize / 2, handleSize, handleSize);

            g2.setTransform(old);
        }

        // Draw marquee selection rectangle if active
        if (selectState.getSelectionRect() != null) {
            Rectangle rect = selectState.getSelectionRect();
            g2.setColor(new Color(0, 0, 255, 50));
            g2.fillRect(rect.x, rect.y, rect.width, rect.height);
            g2.setColor(Color.BLUE);
            g2.drawRect(rect.x, rect.y, rect.width, rect.height);
        }
    }

    public Point getScaledMouseCoordinates(MouseEvent e) {
        if (slide == null) {
            return new Point(e.getX(), e.getY());
        }

        // Convert from screen coordinates to slide model coordinates
        double scaleX = slide.getWidth() / (double) this.getWidth();
        double scaleY = slide.getHeight() / (double) this.getHeight();

        int scaledX = (int) (e.getX() * scaleX);
        int scaledY = (int) (e.getY() * scaleY);

        return new Point(scaledX, scaledY);
    }

}