package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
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

    protected boolean handleWindowClose(Game game, KeyStroke key) {
        if (key != null && key.getKeyType() == KeyType.EOF) {
            game.setState(null);
            return true;
        }
        return false;
    }
}
