package com.t11g04.cluedo.model.game.arena;

import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.Difficulty;
import com.t11g04.cluedo.model.game.elements.Wall;

import java.util.List;

public abstract class ArenaBuilder {
    private final Difficulty difficulty;

    protected ArenaBuilder(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public Arena createArena() {
        Arena arena = new Arena(getWidth(), getHeight(), difficulty);
        arena.setWalls(createWalls());
        return arena;
    }

    protected abstract int getWidth();
    protected abstract int getHeight();
    protected abstract List<Wall> createWalls();
}
