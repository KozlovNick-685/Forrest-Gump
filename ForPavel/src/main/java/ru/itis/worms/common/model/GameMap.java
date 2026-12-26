package ru.itis.worms.common.model;

public class GameMap {

    private final int id;
    private final String name;
    private final int width;
    private final int height;
    private final boolean[][] blocks;

    public GameMap(int id, String name, int width, int height, boolean[][] blocks) {
        this.id = id;
        this.name = name;
        this.width = width;
        this.height = height;
        this.blocks = blocks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean[][] getBlocks() {
        return blocks;
    }

    public boolean isInBounds(int x, int y) {
        if ((x >= this.width || y >= this.height) || (x < 0 || y < 0)) {
            return false;
        } else {
            return true;
        }
    }

    public boolean isSolid(int x, int y) {
        return isInBounds(x, y) && blocks[y][x];
    }

    public void destroyBlock(int x, int y) {
        if (isInBounds(x, y)) {
            blocks[y][x] = false;
        }
    }

}
