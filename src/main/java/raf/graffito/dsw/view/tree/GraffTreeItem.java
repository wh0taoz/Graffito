package raf.graffito.dsw.view.tree;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.model.GraffNode;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;

@Getter
@Setter
public class GraffTreeItem extends DefaultMutableTreeNode {

    private GraffNode graffNode;

    public GraffTreeItem(GraffNode graffNode) {
        super(graffNode);
        this.graffNode = graffNode;
    }

    @Override
    public String toString() {
        return graffNode.getName();
    }

    public void setName(String name) {
        graffNode.setName(name);
    }


}
