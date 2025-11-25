package com.t11g04.cluedo.model.game.elements;

import com.t11g04.cluedo.model.Position;

public abstract class Element {
    private Position position;

    public Element(int x, int y) {
        this.position = new Position(x, y);
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}
