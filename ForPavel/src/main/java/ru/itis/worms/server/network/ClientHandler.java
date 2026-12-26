package ru.itis.worms.server.network;

import com.sun.source.util.SourcePositions;
import ru.itis.worms.common.model.Player;
import ru.itis.worms.common.protocol.Message;

import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable{

    private final Socket socket;
    private final GameSever gameSever;
    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;
    private Player player;


    public ClientHandler(Socket socket, GameSever gameSever) {
        this.socket = socket;
        this.gameSever = gameSever;
    }

    @Override
    public void run() {
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            while(true) {
                String string = bufferedReader.readLine();

                if(string == null) {
                    return;
                }

                Message message = Message.decode(string);
                gameSever.handelMessage(this, message);
                System.out.println(string);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public synchronized void sendMessage(Message message) {
        try {
            String string = message.encode();
            bufferedWriter.write(string);
            bufferedWriter.newLine();
            bufferedWriter.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
}
