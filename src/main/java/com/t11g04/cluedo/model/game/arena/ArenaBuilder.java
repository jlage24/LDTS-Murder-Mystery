package com.t11g04.cluedo.model.game.arena;

import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.elements.Wall;

import java.util.List;

public abstract class ArenaBuilder {
    public Arena createArena() {
        Arena arena = new Arena(getWidth(), getHeight());
        arena.setWalls(createWalls());
        return arena;
    }

    protected abstract int getWidth();
    protected abstract int getHeight();
    protected abstract List<Wall> createWalls();
}
