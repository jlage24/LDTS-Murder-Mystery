package com.t11g04.cluedo.controller.game;

import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.Arena;
import com.googlecode.lanterna.input.KeyStroke;
import com.t11g04.cluedo.model.menu.Menu;
import com.t11g04.cluedo.states.MenuState;

import java.io.IOException;

public class ArenaController {
    private final Arena arena;

    public ArenaController(Arena arena){this.arena = arena; }

    public void step(Game game, GUI gui, long time) throws IOException{
        KeyStroke key = gui.getNextAction();
        if (key == null) return;
        if (key.getKeyType() == KeyType.Character && key.getCharacter() == 'q') {
            game.setState(new MenuState(new Menu()));
        }

        if (key.getKeyType() == KeyType.ArrowUp) {
            movePlayer(arena.getPlayer().getPosition().getUp());
        }
        if (key.getKeyType() == KeyType.ArrowDown) {
            movePlayer(arena.getPlayer().getPosition().getDown());
        }
        if (key.getKeyType() == KeyType.ArrowLeft) {
            movePlayer(arena.getPlayer().getPosition().getLeft());
        }
        if (key.getKeyType() == KeyType.ArrowRight) {
            movePlayer(arena.getPlayer().getPosition().getRight());
        }
    }

    private void movePlayer(Position position) {
        if (arena.isEmpty(position)) {
            arena.getPlayer().setPosition(position);
        }
    }
}
