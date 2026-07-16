package raf.graffito.dsw.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.util.TreeUpdateType;

import java.awt.*;

@Getter
@Setter
public class ColorDecorator{
    private GraffNode decoratedNode;
    @JsonIgnore
    private Color color;

    public ColorDecorator(GraffNode node) {
        this.decoratedNode = node;
        this.color = null;
    }

    public void setColor(Color color) {
        this.color = color;
        decoratedNode.notifyObservers(TreeUpdateType.NODE_UPDATED);
    }

    public boolean hasColor() {
        return color != null;
    }
    public String getName() {
        return decoratedNode.getName();
    }
}
