package com.t11g04.cluedo.controller.menu;

import com.googlecode.lanterna.input.KeyStroke;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.model.menu.Menu;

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
                    // Print to console for now
                    System.out.println("Start Game");
                    // Create arena
                    Arena testArena = new Arena(20, 20);
                    List<Wall> walls = new ArrayList<>();
                    walls.add(new Wall(5, 5));
                    walls.add(new Wall(5, 6));
                    testArena.setWalls(walls);

                    game.setState(new GameState(testArena));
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
