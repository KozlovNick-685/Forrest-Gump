package ru.itis.worms.common.model;


import lombok.*;


public class GameCharacter {

    private final int id;
    private final int playerId;
    private double coordinateX;
    private double coordinateY;
    private double speedX;
    private double speedY;
    private int health;

    public GameCharacter(int id, int playerId, double coordinateX, double coordinateY) {
        this.id = id;
        this.playerId = playerId;
        this.coordinateX = coordinateX;
        this.coordinateY = coordinateY;
        this.health = 100;
    }

    public int getId() {
        return id;
    }

    public int getPlayerId() {
        return playerId;
    }

    public double getCoordinateX() {
        return coordinateX;
    }

    public void setCoordinateX(double coordinateX) {
        this.coordinateX = coordinateX;
    }

    public double getCoordinateY() {
        return coordinateY;
    }

    public void setCoordinateY(double coordinateY) {
        this.coordinateY = coordinateY;
    }

    public double getSpeedX() {
        return speedX;
    }

    public void setSpeedX(double speedX) {
        this.speedX = speedX;
    }

    public double getSpeedY() {
        return speedY;
    }

    public void setSpeedY(double speedY) {
        this.speedY = speedY;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void takeDamage(int damage) {
        if (damage < 0) {
            return;
        } else if(getHealth() >= damage) {
            this.health -= damage;
        } else {
            this.health = 0;
        }
    }

    public boolean isAlive() {
        return getHealth() > 0;
    }
}
