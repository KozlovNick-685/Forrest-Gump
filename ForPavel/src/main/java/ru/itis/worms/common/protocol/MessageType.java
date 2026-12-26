package ru.itis.worms.common.protocol;

public enum MessageType {
    JOIN,
    JOIN_ACCEPTED,
    READY,
    LOBBY_UPDATE,
    GAME_START,
    MOVE,
    JUMP,
    SHOOT,
    STATE_UPDATE,
    TERRAIN_UPDATE,
    END_TURN,
    TURN_CHANGE,
    GAME_OVER,
    DISCONNECT,
    ERROR
}
