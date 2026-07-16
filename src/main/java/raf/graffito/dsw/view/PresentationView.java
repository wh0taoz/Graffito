package raf.graffito.dsw.view;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.model.*;
import raf.graffito.dsw.util.*;

import javax.swing.*;
import java.awt.*;

@Getter
@Setter
public class PresentationView extends JPanel implements TreeObserver {

    private Presentation presentation;
    private JLabel infoLabel;

    public PresentationView() {
        setLayout(new BorderLayout());

        infoLabel = new JLabel("No presentation selected");
        infoLabel.setFont(new Font("Arial", Font.BOLD, 14));
        infoLabel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(infoLabel, BorderLayout.NORTH);
    }

    public void displayPresentation(Presentation newPresentation) {
        if (presentation != null) {
            presentation.removeObserver(this);
        }

        this.presentation = newPresentation;

        if (presentation != null) {
            presentation.addObserver(this);
            updateLabel();
        } else {
            infoLabel.setText("No presentation selected");
        }
    }

    private void updateLabel() {
        if (presentation == null) return;
        infoLabel.setText("Presentation: " + presentation.getName());
    }

    @Override
    public void update(GraffNode changedNode, TreeUpdateType updateType) {
        if (changedNode != presentation) return;

        SwingUtilities.invokeLater(this::repaint);
    }

    public void cleanup() {
        if (presentation != null) {
            presentation.removeObserver(this);
        }
    }
}
