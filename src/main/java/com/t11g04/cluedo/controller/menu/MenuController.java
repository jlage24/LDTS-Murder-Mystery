package com.t11g04.cluedo.controller.menu;

import com.googlecode.lanterna.input.KeyStroke;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.model.menu.Menu;
import com.t11g04.cluedo.states.GameState;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.elements.Wall;
import com.t11g04.cluedo.model.game.elements.Player;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;

public class MenuController {
    private final Menu model;

    public MenuController(Menu model) {
        this.model = model;
    }

    public void step(Game game, KeyStroke key, long time) throws IOException {
        if (key == null) return;

        switch (key.getKeyType()) {
            case ArrowUp:
                model.previousEntry();
                break;
            case ArrowDown:
                model.nextEntry();
                break;
            case Enter:
                if (model.isSelected(0)) {
                    // Create arena
                    Arena arena = new Arena(20, 20);
                    List<Wall> walls = new ArrayList<>();
                    walls.add(new Wall(5, 5));
                    walls.add(new Wall(6, 5));
                    walls.add(new Wall(7, 5));
                    arena.setWalls(walls);

                    Player player = new Player(1, 1);
                    arena.setPlayer(player);

                    game.setState(new GameState(arena));
                }
                if (model.isSelected(1)) {
                    game.setState(null); // this terminates the game
                }
                break;
            default:
                break;
        }
    }
}
