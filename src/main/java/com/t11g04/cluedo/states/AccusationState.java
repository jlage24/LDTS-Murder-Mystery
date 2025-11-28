package com.t11g04.cluedo.states;

import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.controller.menu.AccusationController;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.menu.Accusation;
import com.t11g04.cluedo.viewer.menu.AccusationViewer;

import java.io.IOException;

public class AccusationState  extends State<Accusation> {
    private final AccusationController controller;
    private final AccusationViewer viewer;

    public AccusationState(Accusation model, Arena arena) {
        super(model);
        this.controller = new AccusationController(model, arena);
        this.viewer = new AccusationViewer(model);
    }

    @Override
    public void step(Game game, GUI gui, long time) throws IOException {
        viewer.draw(gui, controller.getActiveRow());
        controller.step(game, gui, time);
    }
}
