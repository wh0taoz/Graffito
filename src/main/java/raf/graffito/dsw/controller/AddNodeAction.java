package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.view.MainFrame;
import raf.graffito.dsw.view.tree.GraffTreeItem;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class AddNodeAction extends AbstractGraffAction{
    public AddNodeAction() {
        putValue(SMALL_ICON, loadIcon("/images/add.png"));
        putValue(NAME, "Add Node");
        putValue(SHORT_DESCRIPTION, "Add Node");
    }


    //otvara dijaloge
    //proverava ima li duplikat po imenu, zatim zove iz TreeImpl za kreiranje
    @Override
    public void actionPerformed(ActionEvent e) {

        String[] types = {"Project", "Presentation", "Slide"};
        String type = (String) JOptionPane.showInputDialog(
                null, "Select node type:", "Add Node",
                JOptionPane.QUESTION_MESSAGE, null, types, types[0]
        );

        if (type == null) return;

        String name = JOptionPane.showInputDialog("Enter " + type + " name:");
        if (name == null || name.trim().isEmpty()) return;

        String author = "";
        if (type.equals("Project") || type.equals("Presentation")) {
            author = JOptionPane.showInputDialog("Enter author:");
            if (author == null || author.trim().isEmpty()) return;
        }
        GraffTreeItem selected = MainFrame.getInstance().getGraffTree().getSelectedItem();
        if(selected == null) selected = ApplicationFramework.getInstance().getGraffTree().getRoot();

        if(selected.getGraffNode().findByName(name) != null){
            JOptionPane.showMessageDialog(null, "Name already exists!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (selected != null)
            MainFrame.getInstance().getGraffTree().makeNewChild(selected, type, name, author);
    }
}
