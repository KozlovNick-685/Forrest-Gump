package ru.itis.worms.common.model;

import java.util.ArrayList;
import java.util.List;

public class GameState {

    private final List<Player> playerList;
    private final GameMap map;
    private Projectile projectile;
    private int currentPlayerId;
    private int currentCharacterId;
    private int remainingTime;
    private GameStatus status;

    public GameState(GameMap map) {
        this.playerList = new ArrayList<>();
        this.map = map;
        this.projectile = null;
        this.currentPlayerId = -1;
        this.currentCharacterId = -1;
        this.remainingTime = 0;
        this.status = GameStatus.WAITING;
    }

    public List<Player> getPlayerList() {
        return playerList;
    }

    public GameMap getMap() {
        return map;
    }

    public Projectile getProjectile() {
        return projectile;
    }

    public void setProjectile(Projectile projectile) {
        this.projectile = projectile;
    }

    public int getCurrentPlayerId() {
        return currentPlayerId;
    }

    public void setCurrentPlayerId(int currentPlayerId) {
        this.currentPlayerId = currentPlayerId;
    }

    public int getCurrentCharacterId() {
        return currentCharacterId;
    }

    public void setCurrentCharacterId(int currentCharacterId) {
        this.currentCharacterId = currentCharacterId;
    }

    public int getRemainingTime() {
        return remainingTime;
    }

    public void setRemainingTime(int remainingTime) {
        this.remainingTime = remainingTime;
    }

    public GameStatus getStatus() {
        return status;
    }

    public void setStatus(GameStatus status) {
        this.status = status;
    }

    public Player getPlayerById(int id) {
        for (Player player : playerList) {
            if(player.getId() == id) {
                return player;
            }
        }
        return null;
    }

    public GameCharacter getCharacterById(int id) {
        for (Player player : playerList) {
            for (GameCharacter character : player.getGameCharacters()) {
                if (character.getId() == id) {
                    return character;
                }
            }
        }
        return null;
    }

    public boolean addPlayer(Player player) {
        if (getStatus() == GameStatus.WAITING && getPlayerById(player.getId()) == null) {
            playerList.add(player);
            return true;
        }
        return false;
    }
}
