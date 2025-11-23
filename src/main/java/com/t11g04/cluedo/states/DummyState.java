package com.t11g04.cluedo.states;

import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;

import java.io.IOException;

public class DummyState extends State<Object> {
    public DummyState(Object model) {
        super(model);
    }

    @Override
    public void step(Game game, GUI gui, long time) throws IOException {
        gui.drawText(5, 5, "It's Functional!", "#FFFFFF");
    }
}
