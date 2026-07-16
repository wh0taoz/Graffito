package raf.graffito.dsw.model;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class Presentation extends GraffNodeComposite{

    private String author;

    //za Jackson
    public Presentation() {
        super("");
    }
    public Presentation(String title, String author) {
        super(title);
        this.author = author;
    }

}
