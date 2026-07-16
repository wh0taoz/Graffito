package raf.graffito.dsw.util.logger;
import raf.graffito.dsw.model.message.Message;

public class ConsoleLogger extends Logger{
    @Override
    public void log(Message message) {
        System.out.println(message.toString());
    }
}
