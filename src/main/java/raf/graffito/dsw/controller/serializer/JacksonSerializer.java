package raf.graffito.dsw.controller.serializer;

import raf.graffito.dsw.model.Project;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class JacksonSerializer implements Serializer {

    private final ObjectMapper objectMapper;

    public JacksonSerializer() {

        this.objectMapper = new ObjectMapper();
        this.objectMapper.enable(com.fasterxml.jackson.databind.SerializationFeature.INDENT_OUTPUT);

    }

    @Override
    public void saveProject(Project project, File file) {
        try {
                objectMapper.writeValue(file, project);
            //System.out.println("Projekat je sačuvan u: " + file.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Project loadProject(File file) {
        try {
            return objectMapper.readValue(file, Project.class);
        } catch (IOException e) {
            e.printStackTrace();
            return null; // Vraćamo null u slučaju greške
        }
    }
}
