package raf.graffito.dsw.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.model.elements.ImageElement;
import raf.graffito.dsw.model.elements.LogoElement;
import raf.graffito.dsw.model.elements.TextElement;
import raf.graffito.dsw.util.TreeObserver;
import raf.graffito.dsw.util.TreeUpdateType;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Project.class, name = "project"),
        @JsonSubTypes.Type(value = Presentation.class, name = "presentation"),
        @JsonSubTypes.Type(value = Slide.class, name = "slide"),
        @JsonSubTypes.Type(value = TextElement.class, name = "text"),
        @JsonSubTypes.Type(value = ImageElement.class, name = "image"),
        @JsonSubTypes.Type(value = LogoElement.class, name = "logo")
})
public abstract class GraffNode {
    public String name;
    @JsonIgnore
    private List<TreeObserver> observers = new ArrayList<>();

    public GraffNode(String name) {
        this.name = name;
    }

    public void addObserver(TreeObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(TreeObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(TreeUpdateType updateType) {
        for (TreeObserver observer : observers) {
            observer.update(this, updateType);
        }
    }

    //salje svojim naslednicama na pretragu
    public GraffNode findByName(String name){
        if (name == null) return null;

        if (name.equals(this.name)) return this;

        return null;
    }
}
