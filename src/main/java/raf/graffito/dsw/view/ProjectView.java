package raf.graffito.dsw.view;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.util.TreeObserver;
import raf.graffito.dsw.util.TreeUpdateType;
import raf.graffito.dsw.model.*;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Getter
@Setter
public class ProjectView extends JPanel implements TreeObserver {
    private Project project;
    private JLabel infoLabel;

    public ProjectView() {
        setLayout(new BorderLayout());

        infoLabel = new JLabel("No project selected");
        infoLabel.setFont(new Font("Arial", Font.BOLD, 14));
        infoLabel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(infoLabel, BorderLayout.NORTH);
    }

    public void displayProject(Project newProject) {
        if (project != null) {
            project.removeObserver(this);
        }

        this.project = newProject;

        if (project != null) {
            project.addObserver(this);
            updateLabel();
        } else {
            infoLabel.setText("No project selected");
        }
    }

    private void updateLabel() {
        if (project == null) return;
        infoLabel.setText("Project: " + project.getTitle() + " | Author: " + project.getAuthor());
    }

    @Override
    public void update(GraffNode changedNode, TreeUpdateType treeUpdateType) {
        if (changedNode != project) return;

        SwingUtilities.invokeLater(this::repaint);
    }

    public void cleanup() {
        if (project != null) {
            project.removeObserver(this);
        }
    }

}
