package raf.graffito.dsw.model.factory;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Presentation;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.message.MessageType;

public class SlideFactory implements NodeFactory{
    @Override
    public GraffNode createNode(String name, String author, GraffNode parent) {
        if(parent instanceof Presentation || parent instanceof Project){
            return new Slide(name);
        }else{
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage("Please select a valid project or presentantion!", MessageType.ERROR);
            return null;
        }

    }
}
