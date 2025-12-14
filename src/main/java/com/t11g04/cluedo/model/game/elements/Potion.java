package com.t11g04.cluedo.model.game.elements;

import com.t11g04.cluedo.model.Position;

public class Potion {
    private final Position position;

    public Potion(Position position) {
        this.position = position;
    }

    public Position getPosition() {
        return position;
    }

    public boolean isAt(Position other) {
        return position.equals(other);
    }
}
