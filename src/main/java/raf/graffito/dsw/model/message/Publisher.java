package raf.graffito.dsw.model.message;

import raf.graffito.dsw.util.logger.MessageListener;

public interface Publisher {
    void addListener(MessageListener listener);
    void removeListener(MessageListener listener);
    void notify(Message message);
}
