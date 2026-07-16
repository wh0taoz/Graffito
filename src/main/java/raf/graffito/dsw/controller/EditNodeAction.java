package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Workspace;
import raf.graffito.dsw.view.MainFrame;
import raf.graffito.dsw.view.tree.GraffTreeItem;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.event.ActionEvent;

public class EditNodeAction extends AbstractGraffAction{
    public EditNodeAction() {
        putValue(SMALL_ICON, loadIcon("/images/edit.png"));
        putValue(NAME, "Edit Node");
        putValue(SHORT_DESCRIPTION, "Edit Node");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        GraffTreeItem selectedNode = MainFrame.getInstance().getGraffTree().getSelectedItem();
        if (selectedNode == null) {
            JOptionPane.showMessageDialog(null, "No node selected!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        //za projekat se otvara dijalog za name i author, zove se njegova specijalna metoda iz TreeImpl
        if(selectedNode.getGraffNode() instanceof Project) {
            //JOptionPane.showMessageDialog(null, "Only projects can have their name and author edited!", "Error", JOptionPane.ERROR_MESSAGE);
            //return;

            GraffTreeItem parentNode = (GraffTreeItem) selectedNode.getParent();


            JTextField nameField = new JTextField(selectedNode.getGraffNode().getName());
            JTextField authorField = new JTextField(((Project) selectedNode.getGraffNode()).getAuthor());

            Object[] message = {
                    "Name:", nameField,
                    "Author:", authorField
            };

            int option = JOptionPane.showConfirmDialog(
                    null,
                    message,
                    "Edit Node",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (option == JOptionPane.OK_OPTION) {
                String newName = nameField.getText().trim();
                String newAuthor = authorField.getText().trim();

                if (!newName.isEmpty() && !newAuthor.isEmpty()) {
                    if (parentNode.getGraffNode().findByName(newName) != null) {
                        JOptionPane.showMessageDialog(null, "Name already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    ApplicationFramework.getInstance().getGraffTree().editProject(newName, newAuthor, selectedNode);
                } else {
                    JOptionPane.showMessageDialog(null, "Fields cannot be empty!", "Warning", JOptionPane.WARNING_MESSAGE);
                }
            }
        }else{

            //za sve ostale cvorove koji nisu Workspace, dijalog je samo za ime, zove se generalna metoda
            if(selectedNode.getGraffNode() instanceof Workspace) {
                JOptionPane.showMessageDialog(null, "Workspace cannot be edited", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            GraffTreeItem parentNode = (GraffTreeItem) selectedNode.getParent();

            JTextField nameField = new JTextField(selectedNode.getGraffNode().getName());
            Object[] message = {
                    "Name:", nameField
            };
            int option = JOptionPane.showConfirmDialog(
                    null,
                    message,
                    "Edit Node",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );
            if (option == JOptionPane.OK_OPTION) {
                String newName = nameField.getText().trim();

                if (!newName.isEmpty()) {
                    if (parentNode.getGraffNode().findByName(newName) != null) {
                        JOptionPane.showMessageDialog(null, "Name already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    ApplicationFramework.getInstance().getGraffTree().editNode(newName, selectedNode);
                } else {
                    JOptionPane.showMessageDialog(null, "Fields cannot be empty!", "Warning", JOptionPane.WARNING_MESSAGE);
                }
            }
        }
    }
}
