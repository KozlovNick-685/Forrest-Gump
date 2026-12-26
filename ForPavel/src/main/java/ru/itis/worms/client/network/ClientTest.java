package ru.itis.worms.client.network;

import ru.itis.worms.common.protocol.Message;
import ru.itis.worms.common.protocol.MessageType;

public class ClientTest {
    public static void main(String[] args) {
        GameClient gameClient = new GameClient("localhost", 5000);
        gameClient.connect();
        Message message = new Message(MessageType.JOIN, new String[]{"Alex"});
        gameClient.sendMessage(message);

    }
}
