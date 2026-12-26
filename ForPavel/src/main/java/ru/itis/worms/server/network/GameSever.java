package ru.itis.worms.server.network;

import ru.itis.worms.common.model.GameState;
import ru.itis.worms.common.model.GameStatus;
import ru.itis.worms.common.model.Player;
import ru.itis.worms.common.protocol.Message;
import ru.itis.worms.common.protocol.MessageType;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class GameSever {

    private final int port;
    private ServerSocket serverSocket;
    private final List<ClientHandler> clientHandlers;
    private final GameState gameState;
    private final AtomicInteger nextPlayerId;

    public GameSever(int port, GameState gameState) {
        this.port = port;
        this.gameState = gameState;
        this.clientHandlers = new CopyOnWriteArrayList<>();
        this.nextPlayerId = new AtomicInteger(1);
    }

    public void startServer() {
        try {

            this.serverSocket = new ServerSocket(5000);
            System.out.println("Server is running");

            while(!serverSocket.isClosed()) {
                Socket socket = serverSocket.accept();
                ClientHandler clientHandler = new ClientHandler(socket, this);
                clientHandlers.add(clientHandler);

                Thread thread = new Thread(clientHandler);
                thread.start();
            }
        } catch (IOException e) {

        }
    }

    public void handelMessage(ClientHandler clientHandler, Message message) {
        switch (message.getType()) {
            case JOIN:
                handleJoin(clientHandler, message);
                break;
            case READY:
                handleReady(clientHandler, message);
                break;
            default:
                System.out.println("Unsupported message type");
        }
    }

    private synchronized void handleJoin(ClientHandler clientHandler, Message message) {
        if (message.getArgs().length != 1) {
            clientHandler.sendMessage(new Message(MessageType.ERROR, new String[]{"INVALID_ARGUMENTS"}));
            return;
        }
        if (message.getArgs()[0].isBlank()) {
            clientHandler.sendMessage(new Message(MessageType.ERROR, new String[]{"INVALID_NAME"}));
            return;
        }
        if (clientHandler.getPlayer() != null) {
            clientHandler.sendMessage(new Message(MessageType.ERROR, new String[]{"ALREADY_JOINED"}));
            return;
        }

        String name = message.getArgs()[0];
        int id = nextPlayerId.getAndIncrement();
        Player player = new Player(id, name);
        boolean added = gameState.addPlayer(player);

        if(!added) {
            clientHandler.sendMessage(new Message(MessageType.ERROR, new String[]{"JOIN_FAILED"}));
            return;
        } else {
            clientHandler.setPlayer(player);
            clientHandler.sendMessage(new Message(MessageType.JOIN_ACCEPTED, new String[]{String.valueOf(id)}));
        }
        broadcastLobby();
    }

    private void broadcast(Message message) {
        for (ClientHandler clientHandler : clientHandlers) {
            if (clientHandler.getPlayer() != null) {
                clientHandler.sendMessage(message);
            }
        }
    }

    private void broadcastLobby() {
        List<String> list = new ArrayList<>();
        for (Player player : gameState.getPlayerList()) {
            list.add(String.valueOf(player.getId()));
            list.add(player.getName());
            list.add(String.valueOf(player.isReady()));
        }
        String[] strings = list.toArray(new String[0]);
        Message message = new Message(MessageType.LOBBY_UPDATE, strings);
        broadcast(message);
    }

    private synchronized void handleReady(ClientHandler clientHandler, Message message) {
        if (clientHandler.getPlayer() == null) {
            clientHandler.sendMessage(new Message(MessageType.ERROR, new String[]{"NOT_JOINED"}));
            return;
        }
        if (gameState.getStatus() != GameStatus.WAITING) {
            clientHandler.sendMessage(new Message(MessageType.ERROR, new String[]{"INVALID_GAME_STATUS"}));
            return;
        }
        if (message.getArgs().length != 1) {
            clientHandler.sendMessage(new Message(MessageType.ERROR, new String[]{"INVALID_ARGUMENTS"}));
            return;
        }
        if (message.getArgs()[0].equals("true") && message.getArgs()[0].equals("false")) {
            clientHandler.sendMessage(new Message(MessageType.ERROR, new String[]{"INVALID_READY_VALUE"}));
            return;
        }
        boolean ready = Boolean.parseBoolean(message.getArgs()[0]);
        clientHandler.getPlayer().setReady(ready);
        broadcastLobby();
        if (canStartGame()) {
            startGame();
        }
    }

    private boolean canStartGame() {
        if (gameState.getStatus() != GameStatus.WAITING || gameState.getPlayerList().size() < 2) {
            return false;
        }
        for (Player player : gameState.getPlayerList()) {
            if (!player.isReady()) {
                return false;
            }
        }
        return true;
    }

    private void startGame() {
        gameState.setStatus(GameStatus.RUNNING);
        Player firstPlayer = gameState.getPlayerList().getFirst();
        gameState.setCurrentPlayerId(firstPlayer.getId());
        gameState.setRemainingTime(30);
        Message message = new Message(MessageType.GAME_START, new String[]{});
        broadcast(message);
    }
}
