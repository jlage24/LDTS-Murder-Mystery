package com.t11g04.cluedo.model.game;

import com.t11g04.cluedo.model.game.elements.Wall;

import java.util.List;

public class Arena {
    private final int width;
    private final int height;
    private List<Wall> walls;

    public Arena(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    public void setWalls(List<Wall> walls) {
        this.walls = walls;
    }
}
