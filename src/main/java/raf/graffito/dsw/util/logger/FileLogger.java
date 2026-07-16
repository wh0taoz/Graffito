package raf.graffito.dsw.util.logger;

import raf.graffito.dsw.model.message.Message;

import java.io.FileWriter;
import java.io.IOException;

public class FileLogger extends Logger{

    @Override
    public void log(Message message) {
        try (FileWriter fileWriter = new FileWriter("src/main/resources/log.txt", true)) {
            fileWriter.write(message.toString());
            fileWriter.write("\n");
        } catch (IOException e) {
            System.err.println("Error writing to log file: " + e.getMessage());
        }
    }
}
