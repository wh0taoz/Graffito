package raf.graffito.dsw.model;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class Workspace extends GraffNodeComposite {

    public Workspace(String name) {
        super(name);
    }

}
