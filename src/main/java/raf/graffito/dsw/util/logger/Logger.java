package raf.graffito.dsw.util.logger;

import raf.graffito.dsw.model.message.Message;

public abstract class Logger implements MessageListener {

    @Override
    public void update(Message message) {
        log(message);
    }

    public abstract void log(Message message);
}
