package com.t11g04.cluedo.controller.menu;

import com.googlecode.lanterna.input.KeyStroke;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.model.game.Difficulty;
import com.t11g04.cluedo.model.game.Distributor;
import com.t11g04.cluedo.model.game.MysteryBuilder;
import com.t11g04.cluedo.model.game.arena.LoaderArenaBuilder;
import com.t11g04.cluedo.model.menu.Menu;
import com.t11g04.cluedo.states.CreditsState;
import com.t11g04.cluedo.states.GameState;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.elements.Wall;
import com.t11g04.cluedo.model.game.elements.Player;
import com.t11g04.cluedo.states.InstructionsState;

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
                    try {
                        Difficulty diff = model.getSelectedDifficulty();
                        // Load the map
                        LoaderArenaBuilder builder = new LoaderArenaBuilder("map", diff);
                        Arena arena = builder.createArena();

                        // Add the Player manually for now
                        arena.setPlayer(new Player(5, 5));
                        MysteryBuilder.configureArena(arena, model.getSelectedDifficulty());
                        Distributor.scatterClues(arena);
                        game.setState(new GameState(arena));
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } else if (model.isSelected(1)) {
                    game.setState(new InstructionsState());
                } else if (model.isSelected(2)) {
                    model.cycleDifficulty();
                } else if (model.isSelected(3)) {
                    game.setState(new CreditsState());
                } else if (model.isSelected(4)) {
                    game.setState(null); // this terminates the game
                }
                break;
            default:
                break;
        }
    }
}
