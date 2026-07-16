package raf.graffito.dsw.view;

import lombok.Getter;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.*;
import raf.graffito.dsw.model.Workspace;
import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.model.message.MessageType;
import raf.graffito.dsw.util.TreeUpdateType;
import raf.graffito.dsw.view.tree.GraffTreeItem;
import raf.graffito.dsw.view.tree.GraffTreeView;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

@Getter
public class GraffTreeImplementation implements GraffTree {

    private GraffTreeView treeView;
    private DefaultTreeModel treeModel;
    private GraffTreeItem root;

    public GraffTreeImplementation() {

    }

    //pravi novi GraffTreeItem cvor, dodaje svom parentu, poziva metodu iz repo za dodavanje njega u model
    @Override
    public void makeNewChild(GraffTreeItem parent, String type, String name, String author) {
        if (!(parent.getGraffNode() instanceof GraffNodeComposite)) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(
                    "Ovde se ne može dodati novi element!", MessageType.ERROR);
            return;
        }

        GraffRepository repo = ApplicationFramework.getInstance().getRepository();
        GraffNode newNode = repo.createNode(type, name, author, (GraffNodeComposite) parent.getGraffNode());
        if(newNode != null) {
            parent.add(new GraffTreeItem(newNode));
            updateTree();
        }
    }
    public void createElement(Element element, Slide slide){
        if(element == null) return;
        GraffTreeItem parent = MainFrame.getInstance().getGraffTree().getSelectedItem();
        if(parent.getGraffNode() != slide){
            for(int i = 0; i<MainFrame.getInstance().getGraffTree().getSelectedItem().getChildCount();i++) {
                parent = (GraffTreeItem) MainFrame.getInstance().getGraffTree().getSelectedItem().getChildAt(i);
                if(parent.getGraffNode() == slide) break;
            }
        }
        parent.add(new GraffTreeItem(element));
        updateTree();
    }

    public void updateTree() {
        updateTree(getSelectedItem());
    }
    public void updateTree(GraffTreeItem item) {
        if (item == null) {
            SwingUtilities.updateComponentTreeUI(treeView);
            return;
        }
        treeView.expandPath(new TreePath(item.getPath()));
        SwingUtilities.updateComponentTreeUI(treeView);
    }

    //brise na frontu, poziva metodu iz repo da obrise iz modela
    @Override
    public void removeNode() {
        GraffTreeItem selected = MainFrame.getInstance().getGraffTree().getSelectedItem();
        if (selected == null) selected = ApplicationFramework.getInstance().getGraffTree().getRoot();
        if (selected == ApplicationFramework.getInstance().getGraffTree().getRoot()) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Workspace cannot be deleted!", MessageType.ERROR);
            return;
        }
        GraffTreeItem parent = (GraffTreeItem) selected.getParent();
        if(parent == null){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Workspace cannot be deleted!", MessageType.ERROR);
            return;
        }
        ApplicationFramework.getInstance().getRepository().removeNode(selected.getGraffNode(), (GraffNodeComposite) parent.getGraffNode());
        parent.remove(selected);
        selected.getGraffNode().notifyObservers(TreeUpdateType.NODE_REMOVED);
        updateTree();
    }

    @Override
    public void removeElement(Element element, Slide slide) {
        GraffTreeItem elementItem = findTreeItem(root, element);
        GraffTreeItem slideItem = findTreeItem(root, slide);

        if(elementItem == null || slideItem == null) return;

        slideItem.remove(elementItem);
        updateTree();
    }
    private GraffTreeItem findTreeItem(GraffTreeItem parent, GraffNode node) {
        if (parent.getGraffNode() == node) return parent;

        for (int i = 0; i < parent.getChildCount(); i++) {
            GraffTreeItem child = (GraffTreeItem) parent.getChildAt(i);
            GraffTreeItem found = findTreeItem(child, node);
            if (found != null) return found;
        }

        return null;
    }

    //rename project na frontu, zove metodu iz repo, specificno za projekat zbog author
    @Override
    public void editProject(String newName, String newAuthor, GraffTreeItem node) {
        if (node.getGraffNode() instanceof Project)
            ApplicationFramework.getInstance().getRepository().editProject(newName, newAuthor, (Project) node.getGraffNode());
        treeModel.nodeChanged(node);
        node.setName(newName);

        node.getGraffNode().notifyObservers(TreeUpdateType.NODE_UPDATED);
        updateTree();
    }

    //generalizacija prethodne metode
    @Override
    public void editNode(String newName, GraffTreeItem node) {
        if(!(node.getGraffNode() instanceof Project))
            ApplicationFramework.getInstance().getRepository().editNode(newName, node.getGraffNode());
        node.setName(newName);
        node.getGraffNode().notifyObservers(TreeUpdateType.NODE_UPDATED);
        updateTree();
    }

    public void reloadWholeTreeAndExpandAll() {
        DefaultTreeModel model = (DefaultTreeModel) treeView.getModel();
        model.reload();

        GraffTreeItem rootItem = (GraffTreeItem) model.getRoot();
        expandAll(new TreePath(rootItem.getPath()));
    }

    private void expandAll(TreePath parent) {
        Object node = parent.getLastPathComponent();
        if (node instanceof GraffTreeItem treeNode) {
            for (int i = 0; i < treeNode.getChildCount(); i++) {
                GraffTreeItem child = (GraffTreeItem) treeNode.getChildAt(i);
                expandAll(parent.pathByAddingChild(child));
            }
        }
        treeView.expandPath(parent);
    }

    @Override
    public void reloadFromModel(Project project) {
        GraffTreeItem projectItem = new GraffTreeItem(project);
        root.add(projectItem);
        loadChildren(project, projectItem);
        reloadWholeTreeAndExpandAll();
    }
    @Override
    public void reloadFromPattern(Project project) {
        loadChildren(project, getSelectedItem());
        reloadWholeTreeAndExpandAll();
    }
    private void loadChildren(GraffNode node, GraffTreeItem parent) {
        if(node instanceof GraffNodeComposite compNode){
            if(!compNode.getChildren().isEmpty()){
                for(GraffNode child : compNode.getChildren()){
                    GraffTreeItem childItem = new GraffTreeItem(child);
                    parent.add(childItem);
                    System.out.println(child);
                    loadChildren(child, childItem);
                }
            }
        }
    }

    @Override
    public GraffTreeItem getSelectedItem() {
        return (GraffTreeItem) treeView.getLastSelectedPathComponent();
    }

    @Override
    public GraffTreeView generateTree(GraffNode rootNode) {
        Workspace workspace = ApplicationFramework.getInstance().getRepository().getWorkspace();
        root = new GraffTreeItem(workspace);
        treeModel = new DefaultTreeModel(root);
        treeView = new GraffTreeView(treeModel);

        return treeView;
    }

}
