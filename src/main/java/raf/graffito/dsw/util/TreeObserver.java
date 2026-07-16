package raf.graffito.dsw.util;

import raf.graffito.dsw.model.GraffNode;

public interface TreeObserver {
    void update(GraffNode changedNode, TreeUpdateType updateType);
}
