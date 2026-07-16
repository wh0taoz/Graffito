package raf.graffito.dsw.view.tree;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

public class GraffTreeView extends JTree {
    public GraffTreeView(DefaultTreeModel defaultTreeModel) {
        setModel(defaultTreeModel);
        setEditable(true);
        setToggleClickCount(3);
    }
}
