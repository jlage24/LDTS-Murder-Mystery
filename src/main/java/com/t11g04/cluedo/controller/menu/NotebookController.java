package com.t11g04.cluedo.controller.menu;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.Notebook;
import com.t11g04.cluedo.states.GameState;

import java.io.IOException;

public class NotebookController {
    private final Notebook model;
    private final Arena arena;

    public NotebookController(Notebook model, Arena arena) {
        this.model = model;
        this.arena = arena;
    }

    public void step(Game game, KeyStroke key, long time) throws IOException {
        if (key == null) return;

        // Press 'N' or 'ESC' to return to the game
        if (key.getKeyType() == KeyType.Escape ||
            (key.getKeyType() == KeyType.Character && (key.getCharacter() == 'n' || key.getCharacter() == 'N'))) {
            // Go back to the arena
            game.setState(new GameState(arena));
        }
    }
}
