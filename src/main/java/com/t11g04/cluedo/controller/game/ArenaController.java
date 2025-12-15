package com.t11g04.cluedo.controller.game;

import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.Arena;
import com.googlecode.lanterna.input.KeyStroke;
import com.t11g04.cluedo.model.game.Difficulty;
import com.t11g04.cluedo.model.game.elements.ClueItem;
import com.t11g04.cluedo.model.game.items.Card;
import com.t11g04.cluedo.model.menu.Menu;
import com.t11g04.cluedo.states.*;
import com.t11g04.cluedo.model.menu.Accusation;
import com.t11g04.cluedo.model.game.elements.Culprit;
import com.t11g04.cluedo.model.game.CulpritPathfinder;


import java.io.IOException;
import java.util.List;

public class ArenaController {
    private final Arena arena;

    public ArenaController(Arena arena){this.arena = arena; }

    public void step(Game game, GUI gui, long time) throws IOException{
        KeyStroke key = gui.getNextAction();
        if (key == null) return;

        if (key.getKeyType() == KeyType.EOF) {
            game.setState(null);
            return;
        }

        if (key.getKeyType() == KeyType.Character &&
                (key.getCharacter() == 'n' || key.getCharacter() == 'N')) {
            game.setState(new NotebookState(arena.getNotebook(), arena));
            return;
        }

        if (key.getKeyType() == KeyType.Escape) {
            game.setState(new MenuState(new Menu()));
        }

        if (key.getKeyType() == KeyType.Character &&
                (key.getCharacter() == 'a' || key.getCharacter() == 'A')) {
            game.setState(new AccusationState(new Accusation(), arena));
            return;
        }

        if (key.getKeyType() == KeyType.Character &&
                (key.getCharacter() == 'i' || key.getCharacter() == 'I')) {
            game.setState(new InstructionsState(arena));
            return;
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

        updateCulprit(game);
    }

    private void checkClueCollection() {
        Position playerPos = arena.getPlayer().getPosition();
        List<ClueItem> items = arena.getClues();

        for (int i = 0; i < items.size(); i++) {
            ClueItem item = items.get(i);
            if (item.getPosition().equals(playerPos)) {
                Card foundCard = item.getCard(); // get card
                arena.getNotebook().addCard(foundCard); // add to notebook
                items.remove(i);
                break;
            }
        }
    }

    private void movePlayer(Position position) {
        if (arena.isEmpty(position)) {
            arena.getPlayer().setPosition(position);
            arena.getPlayer().incrementSteps();
            arena.onPlayerMoved();
            checkClueCollection();
        }
    }

    private void updateCulprit(Game game){
        Culprit culprit = arena.getCulprit();
        if (culprit == null) return;
        if (!culprit.shouldMove()) return;

        if (arena.getDifficulty() == Difficulty.HARD) {
            if (!arena.culpritShouldMoveNow()) return;
        }

        Position from = culprit.getPosition();
        Position target = arena.getPlayer().getPosition();
        Position next = CulpritPathfinder.getNextStepTowardsPlayer(arena, from, target);
        culprit.setPosition(next);

        if (next.equals(arena.getPlayer().getPosition())){
            game.setState(new LoseState(arena.getSolution()));
        }
    }



}
