package raf.graffito.dsw.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.model.elements.Element;
import raf.graffito.dsw.model.strategy.PixelMatrixStrategy;
import raf.graffito.dsw.model.strategy.SpaceCheckStrategy;
import raf.graffito.dsw.model.strategy.SumAreaStrategy;

import java.awt.*;

@Getter
@Setter
public class Slide extends GraffNodeComposite{

    private int width = 1920;
    private int height = 1080;
    @JsonIgnore
    private SpaceCheckStrategy strategy = new PixelMatrixStrategy();

    //za Jackson
    public Slide() {
        super("");
    }
    public Slide(String name){
        super(name);
    }

    public Element elementAt(int x, int y) {
        // prolazi od poslednjeg ka prvom jer se poslednji dodati elementi renderuju "iznad"
        for (int i = getChildren().size() - 1; i >= 0; i--) {
            if (getChildren().get(i) instanceof Element element) {
                if (element.contains(x, y)) {
                    return element;
                }
            }
        }
        return null;
    }
    public boolean hasEnoughSpace() {
        return strategy.hasEnoughSpace(this);
    }

    public void setSpaceStrategy(SpaceCheckStrategy strategy) {
        this.strategy = strategy;
    }
}
