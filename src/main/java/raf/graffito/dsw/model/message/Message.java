package raf.graffito.dsw.model.message;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Getter
@Setter
public class Message{

    private String content;
    private MessageType type;
    private String timestamp;

    public Message(String content, MessageType type) {
        this.content = content;
        this.type = type;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm"));
    }

    @Override
    public String toString() {
        return "[" + type + "] " + "[" + timestamp + "] " + content;
    }

}
