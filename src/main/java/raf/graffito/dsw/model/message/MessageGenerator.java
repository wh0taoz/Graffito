package raf.graffito.dsw.model.message;

import java.util.ArrayList;
import java.util.List;

import raf.graffito.dsw.util.logger.MessageListener;

public class MessageGenerator implements Publisher {
    private List<MessageListener> listeners = new ArrayList<>();

    public MessageGenerator() {
    }

    public void addListener(MessageListener listener){
        listeners.add(listener);
    }
    public void removeListener(MessageListener listener){
        listeners.remove(listener);
    }

    public void generateMessage(String content, MessageType type){
        Message message = new Message(content, type);
        notify(message);
    }
    public void notify(Message message){
        for (MessageListener listener : listeners){
            listener.update(message);
        }
    }

}
