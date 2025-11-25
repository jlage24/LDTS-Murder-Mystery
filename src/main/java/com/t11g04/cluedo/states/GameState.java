package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.viewer.game.ArenaViewer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GameState extends State<Arena>{
    private final ArenaViewer viewer;

    public GameState(Arena arena){
        super(arena);
        this.viewer = new ArenaViewer();
    }

    @Override
    public void step(Game game, GUI gui, long time) throws IOException{
        viewer.draw(gui, getModel());
    }
}
