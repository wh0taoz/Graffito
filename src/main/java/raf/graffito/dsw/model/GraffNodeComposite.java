package raf.graffito.dsw.model;
import lombok.Getter;
import raf.graffito.dsw.util.TreeUpdateType;

import java.util.*;

@Getter
public abstract class GraffNodeComposite extends GraffNode {

    //projedinacne klase modela nemaju listu svoje dece jer se kroz ovu klasu vec pamte
    private List<GraffNode> children;

    public GraffNodeComposite(String name) {
        super(name);
        children = new ArrayList<>();
    }

    public void addChild(GraffNode child){

        children.add(child);
        notifyObservers(TreeUpdateType.NODE_ADDED);
    }

    public void removeChild(GraffNode child){

        children.remove(child);
        notifyObservers(TreeUpdateType.NODE_REMOVED);
    }
    @Override
    public GraffNode findByName(String name){
        if (name == null) return null;

        if (name.equals(getName())) return this;

        for (GraffNode child : children){
            GraffNode result = child.findByName(name);
            if (result != null) {
                return result;
            }
        }
        return null;
    }


}
