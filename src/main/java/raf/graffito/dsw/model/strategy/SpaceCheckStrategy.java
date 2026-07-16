package raf.graffito.dsw.model.strategy;

import raf.graffito.dsw.model.Slide;

public interface SpaceCheckStrategy {
    boolean hasEnoughSpace(Slide slide);
}
