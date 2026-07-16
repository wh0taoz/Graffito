package raf.graffito.dsw.view;

import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.view.tree.GraffTreeItem;
import raf.graffito.dsw.view.tree.GraffTreeView;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;

public interface GraffTree {
    void makeNewChild(GraffTreeItem parent, String type, String name, String author);
    void createElement(Element element, Slide slide);
    void removeNode();
    void removeElement(Element element, Slide slide);

    void editProject(String newName, String newAuthor, GraffTreeItem node);
    void editNode(String newName, GraffTreeItem node);

    void reloadFromModel(Project project);
    void reloadFromPattern(Project project);

    GraffTreeItem getSelectedItem();

    GraffTreeView generateTree(GraffNode rootNode);
}
