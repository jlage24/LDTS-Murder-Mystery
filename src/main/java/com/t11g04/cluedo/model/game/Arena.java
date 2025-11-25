package com.t11g04.cluedo.model.game;

import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.elements.Player;
import com.t11g04.cluedo.model.game.elements.Wall;

import java.util.List;

public class Arena {
    private final int width;
    private final int height;
    private List<Wall> walls;
    private Player player;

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

    public Player getPlayer(){return player; }

    public List<Wall> getWalls() {
        return walls;
    }

    public void setWalls(List<Wall> walls) {
        this.walls = walls;
    }

    public void setPlayer(Player player){this.player = player; }

    public boolean isEmpty(Position position){
        // Check bounds
        if (position.getX() < 0 || position.getX() >= width || position.getY() < 0 || position.getY() >= height) return false;
        // Check Walls
        for (Wall wall : walls){
            if (wall.getPosition().equals(position)) return false;
        }
        return true;
    }
}
