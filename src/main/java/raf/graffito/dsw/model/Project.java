package raf.graffito.dsw.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;
import raf.graffito.dsw.util.TreeUpdateType;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class Project extends GraffNodeComposite{

    private String title;
    private String author;
    private Integer numberOfSlides;
    private Integer numberOfPresentations;

    @JsonIgnore
    private File file;
    @JsonIgnore
    private boolean changed;

    //za Jackson
    public Project(){
        super("");

    }
    public Project(String title, String author, Integer numberofSlides, Integer numberofPresentations) {
        super(title);
        this.title = title;
        this.author = author;
        this.numberOfSlides = numberofSlides;
        this.numberOfPresentations = numberofPresentations;
        this.changed = true;
    }

    public void editProject(String title, String author) {
        this.title = title;
        this.author = author;
        System.out.println("Project renamed to " + this.title);
        this.changed = true;
        //notifyObservers(TreeUpdateType.NODE_UPDATED);
    }

}
