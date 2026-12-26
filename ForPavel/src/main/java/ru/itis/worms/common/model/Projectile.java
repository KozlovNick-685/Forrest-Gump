package ru.itis.worms.common.model;

public class Projectile {

    private final int id;
    private final int gameCharacterId;
    private double coordinateX;
    private double coordinateY;
    private double speedX;
    private double speedY;
    private final int damage;
    private final double radius;

    public Projectile(int id, int gameCharacterId, double coordinateX, double coordinateY, double speedX, double speedY, int damage, double radius) {
        this.id = id;
        this.gameCharacterId = gameCharacterId;
        this.coordinateX = coordinateX;
        this.coordinateY = coordinateY;
        this.speedX = speedX;
        this.speedY = speedY;
        this.damage = damage;
        this.radius = radius;
    }

    public int getId() {
        return id;
    }

    public int getGameCharacterId() {
        return gameCharacterId;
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

    public int getDamage() {
        return damage;
    }

    public double getRadius() {
        return radius;
    }


}
