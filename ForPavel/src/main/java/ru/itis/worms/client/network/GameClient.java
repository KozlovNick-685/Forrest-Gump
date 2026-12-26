package ru.itis.worms.client.network;

import ru.itis.worms.common.protocol.Message;

import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;

public class GameClient {

    private final String host;
    private final int port;
    private Socket socket;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;

    public GameClient(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public void connect() {
        try {
            socket = new Socket(host, port);
            bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            System.out.println("Connected to server");
            Thread thread = new Thread(() -> listen());
            thread.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void sendMessage(Message message) {
        try {
            String string = message.encode();
            bufferedWriter.write(string);
            bufferedWriter.newLine();
            bufferedWriter.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void disconnect() {
        try {
            if(socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void listen() {
        try {
            while(true) {
                String string = bufferedReader.readLine();
                if(string == null) {
                    return;
                }
                Message message = Message.decode(string);
                System.out.println(message.encode());
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            disconnect();
        }
    }

}
