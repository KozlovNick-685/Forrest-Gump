package ru.itis.worms.server.network;

import ru.itis.worms.common.model.GameMap;
import ru.itis.worms.common.model.GameState;

public class ServerTest {
    public static void main(String[] args) {
        GameMap map = new GameMap(1, "test", 100, 100, new boolean[100][100]);
        GameState gameState = new GameState(map);
        GameSever gameSever = new GameSever(5000, gameState);
        gameSever.startServer();
    }
}
