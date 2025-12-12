package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.controller.menu.NotebookController;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.Notebook;
import com.t11g04.cluedo.viewer.menu.NotebookViewer;

import java.io.IOException;

public class NotebookState extends State<Notebook> {
    private final NotebookViewer viewer;
    private final NotebookController controller;

    public NotebookState(Notebook model, Arena arena) {
        super(model);
        this.viewer = new NotebookViewer(model);
        this.controller = new NotebookController(model, arena);
    }

    @Override
    public void step(Game game, GUI gui, long time) throws IOException {
        KeyStroke key = gui.getNextAction();
        if (handleWindowClose(game, key)) return;
        controller.step(game, key, time);
        viewer.draw(gui);
    }
}
