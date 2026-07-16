package raf.graffito.dsw.model.factory;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Presentation;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.message.MessageType;

public class PresentationFactory implements NodeFactory{
    @Override
    public GraffNode createNode(String name, String author, GraffNode parent) {
        if(parent instanceof Project){
            return new Presentation(name, author);
        }else {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Presentation can be added only on a project!", MessageType.ERROR);
            return null;
        }
    }
}
