package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.controller.game.ArenaController;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.viewer.game.ArenaViewer;
import com.t11g04.cluedo.viewer.game.HUDViewer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GameState extends State<Arena>{
    private final ArenaViewer viewer;
    private final ArenaController controller;
    private final HUDViewer hudViewer;
    private long frameCount = 0;

    public GameState(Arena arena){
        super(arena);
        this.viewer = new ArenaViewer();
        this.controller = new ArenaController(arena);
        this.hudViewer = new HUDViewer();
    }

    @Override
    public void step(Game game, GUI gui, long time) throws IOException{
        viewer.draw(gui, getModel());
        hudViewer.draw(gui, getModel(), frameCount);
        controller.step(game, gui, time);
        frameCount++;
    }
}
