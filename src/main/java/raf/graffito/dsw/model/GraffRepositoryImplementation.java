package raf.graffito.dsw.model;

import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.model.factory.NodeFactory;
import raf.graffito.dsw.model.factory.PresentationFactory;
import raf.graffito.dsw.model.factory.ProjectFactory;
import raf.graffito.dsw.model.factory.SlideFactory;
import raf.graffito.dsw.model.message.MessageGenerator;
import raf.graffito.dsw.model.message.MessageType;
import raf.graffito.dsw.util.TreeUpdateType;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
public class GraffRepositoryImplementation implements GraffRepository {
    private Workspace workspace;
    private Map<String, NodeFactory> factories = new HashMap<>();
    private Map<GraffNode, ColorDecorator> colorDecorators = new HashMap<>();

    public GraffRepositoryImplementation(Workspace workspace) {
        this.workspace = workspace;

        factories.put("Project", new ProjectFactory());
        factories.put("Presentation", new PresentationFactory());
        factories.put("Slide", new SlideFactory());
    }


    //zove fabriku na osnovu tipa instance koja treba da se kreira, zatim dodaje instancu na parenta
    public GraffNode createNode(String type, String name, String author, GraffNodeComposite parent) {
        NodeFactory factory = factories.get(type);
        if (factory == null) return null;

        GraffNode node = factory.createNode(name, author, parent);
        if (node != null) {

            parent.addChild(node);
            return node;
        }
        return null;
    }

    //brise svu decu selektovanog cvora ako je kompozitni (kroz kopiju liste!!)
    // zatim brise i njega samog sa svog parenta
    @Override
    public boolean removeNode(GraffNode node, GraffNodeComposite parent) {
        if(node instanceof Workspace) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Workspace cannot be deleted!", MessageType.ERROR);
            return false;
        }
        if(node instanceof Project || node instanceof Presentation) {
            for(GraffNode child : new ArrayList<>(((GraffNodeComposite)node).getChildren())) {
                ((GraffNodeComposite) node).removeChild(child);
            }
            parent.removeChild(node);
            System.out.println("Child deleted");
            return true;
        }
        if(node instanceof Slide){
            parent.removeChild(node);
            return true;
        }
        return false;
    }

    //menja name and author datog projekta, specificno za projekat zbog author
    @Override
    public void editProject(String projectName, String author, Project parent) {
        parent.editProject(projectName, author);
        parent.notifyObservers(TreeUpdateType.NODE_UPDATED);
    }

    //generalizacija prethodne, menja samo name
    @Override
    public void editNode(String newName, GraffNode node) {
        node.setName(newName);
    }


    public ColorDecorator getColorDecorator(GraffNode node) {
        if (!colorDecorators.containsKey(node)) {
            colorDecorators.put(node, new ColorDecorator(node));
        }
        return colorDecorators.get(node);
    }

    public void setNodeColor(GraffNode node, Color color) {
        ColorDecorator decorator = getColorDecorator(node);
        decorator.setColor(color);
    }

    public Color getNodeColor(GraffNode node) {
        ColorDecorator decorator = getColorDecorator(node);
        return decorator.getColor();
    }

    public boolean hasNodeColor(GraffNode node) {
        return colorDecorators.containsKey(node) && colorDecorators.get(node).hasColor();
    }

}
