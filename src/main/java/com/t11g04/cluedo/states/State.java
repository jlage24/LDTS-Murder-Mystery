package com.t11g04.cluedo.states;

import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;

import java.io.IOException;

public abstract class State<T> {
    private final T model;

    public State(T model) {
        this.model = model;
    }

    public T getModel() {
        return model;
    }

    public abstract void step(Game game, GUI gui, long time) throws IOException;
}
