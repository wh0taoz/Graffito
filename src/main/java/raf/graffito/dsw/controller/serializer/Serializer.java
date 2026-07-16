package raf.graffito.dsw.controller.serializer;

import raf.graffito.dsw.model.Project;

import java.io.File;

public interface Serializer {
    void saveProject(Project project, File file);
    Project loadProject(File file);
}
