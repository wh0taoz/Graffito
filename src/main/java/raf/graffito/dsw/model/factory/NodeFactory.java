package raf.graffito.dsw.model.factory;

import raf.graffito.dsw.model.GraffNode;

public interface NodeFactory {
    GraffNode createNode(String name, String author, GraffNode parent);
}
