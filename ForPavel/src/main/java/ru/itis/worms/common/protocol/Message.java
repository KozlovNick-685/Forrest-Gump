package ru.itis.worms.common.protocol;

import java.util.Arrays;

public class Message {

    private final MessageType type;
    private final String[] args;

    public Message(MessageType type, String[] args) {
        this.type = type;
        this.args = args;
    }

    public MessageType getType() {
        return type;
    }

    public String[] getArgs() {
        return args;
    }

    public String encode() {
        StringBuilder stringBuilder = new StringBuilder(type.name());
        for (String arg : args) {
            stringBuilder.append(":").append(arg);
        }
        return stringBuilder.toString();
    }

    public static Message decode(String string) {
        if(string != null && !string.isBlank()) {
            String[] str = string.split(":", -1);
            MessageType messageType = MessageType.valueOf(str[0]);
            String[] args = Arrays.copyOfRange(str, 1, str.length);
            return new Message(messageType, args);
        } throw new IllegalArgumentException("Illegal argument");
    }
}
