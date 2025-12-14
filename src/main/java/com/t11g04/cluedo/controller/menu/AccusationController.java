package com.t11g04.cluedo.controller.menu;


import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.Solution;
import com.t11g04.cluedo.model.menu.Accusation;
import com.t11g04.cluedo.states.GameState;
import com.t11g04.cluedo.states.WinState;
import com.t11g04.cluedo.states.LoseState;

import java.io.IOException;

public class AccusationController {
    private final Accusation model;
    private final Arena arena;
    private int activeRow = 0; // 0 = Suspect, 1 = Weapon, 2 = Room

    public AccusationController(Accusation model, Arena arena) {
        this.model = model;
        this.arena = arena;
    }

    public void step(Game game, GUI gui, long time) throws IOException {
        KeyStroke key = gui.getNextAction();

        if (key != null) {
            if (key.getKeyType() == KeyType.ArrowLeft) {
                activeRow = (activeRow - 1 + 3) % 3;
            } else if (key.getKeyType() == KeyType.ArrowRight) {
                activeRow = (activeRow + 1) % 3;
            } else if (key.getKeyType() == KeyType.ArrowUp) {
                changeSelection(-1);
            } else if (key.getKeyType() == KeyType.ArrowDown) {
                changeSelection(1);
            } else if (key.getKeyType() == KeyType.Enter) {
                checkAccusation(game);
            } else if (key.getKeyType() == KeyType.EOF) {
                game.setState(null);
            } else if (key.getKeyType() == KeyType.Escape ||
                    (key.getKeyType() == KeyType.Character && (key.getCharacter() == 'a' || key.getCharacter() == 'A'))) {
                // Go back to the arena
                game.setState(new GameState(arena));
            }
        }
    }

    private void changeSelection(int direction) {
        if (activeRow == 0) { // Suspect
            if (direction > 0) model.nextSuspect();
            else model.prevSuspect();
        } else if (activeRow == 1) { // Weapon
            if (direction > 0) model.nextWeapon();
            else model.prevWeapon();
        } else if (activeRow == 2) { // Room
            if (direction > 0) model.nextRoom();
            else model.prevRoom();
        }
    }

    private void checkAccusation(Game game) {
        Solution solution = arena.getSolution();

        boolean correct = solution.check(
                model.getSelectedSuspect(),
                model.getSelectedWeapon(),
                model.getSelectedRoom()
        );

        if (correct) {
            game.setState(new WinState());
        } else {
            game.setState(new LoseState(solution));
        }
    }

    public int getActiveRow() {
        return activeRow;
    }
}
