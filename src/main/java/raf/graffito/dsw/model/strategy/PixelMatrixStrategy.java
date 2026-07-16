package raf.graffito.dsw.model.strategy;

import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.elements.Element;

import java.awt.*;

public class PixelMatrixStrategy implements SpaceCheckStrategy {
    @Override
    public boolean hasEnoughSpace(Slide slide) {
        int w = slide.getWidth();
        int h = slide.getHeight();

        boolean[][] occupied = new boolean[w][h];

        for (GraffNode child : slide.getChildren()) {
            if (child instanceof Element e) {
                Rectangle r = e.getBounds();

                for (int x = r.x; x < r.x + r.width && x < w; x++) {
                    for (int y = r.y; y < r.y + r.height && y < h; y++) {
                        if (x >= 0 && y >= 0) {
                            occupied[x][y] = true;
                        }
                    }
                }
            }
        }

        int occupiedCount = 0;
        for (int x = 0; x < w; x++)
            for (int y = 0; y < h; y++)
                if (occupied[x][y]) occupiedCount++;

        double slideArea = w * h;
        double freeArea = slideArea - occupiedCount;

        return freeArea >= 0.2 * slideArea;

    }
}
