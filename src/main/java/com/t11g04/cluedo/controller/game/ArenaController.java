package com.t11g04.cluedo.controller.game;

import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.Arena;
import com.googlecode.lanterna.input.KeyStroke;
import java.io.IOException;

public class ArenaController {
    private final Arena arena;

    public ArenaController(Arena arena){this.arena = arena; }

    public void step(Game game, GUI gui, long time) throws IOException{
        KeyStroke key = gui.getNextAction();
        if (key == null) return;
        if (key.getKeyType() == com.googlecode.lanterna.input.KeyType.Character && key.getCharacter() == 'q'){
            game.setState(new com.t11g04.cluedo.states.MenuState(new com.t11g04.cluedo.model.menu.Menu()));
        }
    }
}
