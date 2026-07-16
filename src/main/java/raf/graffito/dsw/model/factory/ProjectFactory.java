package raf.graffito.dsw.model.factory;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Workspace;
import raf.graffito.dsw.model.message.MessageType;

public class ProjectFactory implements NodeFactory{
    @Override
    public GraffNode createNode(String name, String author, GraffNode parent) {
        if(parent instanceof Workspace){
            return new Project(name, author, 0, 0);
        }
        else {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Project can be added only on workspace!", MessageType.ERROR);
            return null;
        }
    }
}
