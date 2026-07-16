package raf.graffito.dsw.model;

import raf.graffito.dsw.view.tree.GraffTreeItem;

import java.awt.*;

public interface GraffRepository {
    GraffNode createNode(String type, String name, String author, GraffNodeComposite parent);
    boolean removeNode(GraffNode node, GraffNodeComposite parent);
    void editProject(String projectName, String author, Project project);
    void editNode(String newName, GraffNode node);

    Workspace getWorkspace();

    ColorDecorator getColorDecorator(GraffNode node);
    void setNodeColor(GraffNode node, Color color);
    Color getNodeColor(GraffNode node);
}
