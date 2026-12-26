package ru.itis.worms.common.model;

import lombok.*;

import java.util.ArrayList;
import java.util.List;



public class Player {

    private final int id;
    private final String name;
    private final List<GameCharacter> gameCharacters;
    private boolean ready;

    public Player(int id, String name) {
        this.id = id;
        this.name = name;
        this.gameCharacters = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<GameCharacter> getGameCharacters() {
        return gameCharacters;
    }

    public boolean isReady() {
        return ready;
    }

    public void setReady(boolean ready) {
        this.ready = ready;
    }


}
