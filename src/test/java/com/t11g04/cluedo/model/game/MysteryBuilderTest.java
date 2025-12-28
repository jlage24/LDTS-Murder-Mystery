package com.t11g04.cluedo.model.game;

import com.t11g04.cluedo.model.game.items.Card;
import com.t11g04.cluedo.model.game.elements.Player;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class MysteryBuilderTest {

    @Test
    void solutionCardsAreNotInNotebookOrScatteredClues() {
        Arena arena = new Arena(10, 10, Difficulty.NORMAL);
        arena.setWalls(new ArrayList<>());
        arena.setPlayer(new Player(1, 1));
        MysteryBuilder.configureArena(arena, Difficulty.NORMAL);

        Solution solution = arena.getSolution();

        String suspectName = solution.getMurderer().name();
        String weaponName = solution.getWeapon().name();
        String roomName = solution.getScene().name();

        for (Card card : arena.getNotebook().getHand()) {
            if (card.getType() == Card.Type.SUSPECT) {
                assertNotEquals(suspectName, card.getName(),
                        "O suspeito da solução não deve estar no hand inicial");
            }
            if (card.getType() == Card.Type.WEAPON) {
                assertNotEquals(weaponName, card.getName(),
                        "A arma da solução não deve estar no hand inicial");
            }
            if (card.getType() == Card.Type.ROOM) {
                assertNotEquals(roomName, card.getName(),
                        "A sala da solução não deve estar no hand inicial");
            }
        }

        for (Card card : arena.getScatteredClues()) {
            if (card.getType() == Card.Type.SUSPECT) {
                assertNotEquals(suspectName, card.getName(),
                        "O suspeito da solução não deve estar nas clues espalhadas");
            }
            if (card.getType() == Card.Type.WEAPON) {
                assertNotEquals(weaponName, card.getName(),
                        "A arma da solução não deve estar nas clues espalhadas");
            }
            if (card.getType() == Card.Type.ROOM) {
                assertNotEquals(roomName, card.getName(),
                        "A sala da solução não deve estar nas clues espalhadas");
            }
        }
    }

    @Test
    void notebookStartsWithThreeCards() {
        Arena arena = new Arena(10, 10, Difficulty.NORMAL);
        arena.setWalls(new ArrayList<>());
        arena.setPlayer(new Player(1, 1));
        MysteryBuilder.configureArena(arena, Difficulty.NORMAL);

        assertEquals(3, arena.getNotebook().getHand().size());
    }

    @Test
    void culpritIsPlacedOnMap() {
        Arena arena = new Arena(10, 10, Difficulty.NORMAL);
        arena.setWalls(new ArrayList<>());
        arena.setPlayer(new Player(1, 1));
        MysteryBuilder.configureArena(arena, Difficulty.NORMAL);

        assertNotNull(arena.getCulprit(), "Culprit deve ser criado");

        int x = arena.getCulprit().getPosition().getX();
        int y = arena.getCulprit().getPosition().getY();

        assertTrue(x >= 0 && x < arena.getWidth(),
                "Culprit X deve estar dentro dos limites");
        assertTrue(y >= 0 && y < arena.getHeight(),
                "Culprit Y deve estar dentro dos limites");
    }

    @Test
    void allCardsAreDistributed() {
        Arena arena = new Arena(10, 10, Difficulty.NORMAL);
        arena.setWalls(new ArrayList<>());
        arena.setPlayer(new Player(1, 1));
        MysteryBuilder.configureArena(arena, Difficulty.NORMAL);

        int handSize = arena.getNotebook().getHand().size();
        int scatteredSize = arena.getScatteredClues().size();
        int solutionSize = 3;

        assertEquals(3, handSize, "Hand deve começar com 3 cartas");

        assertTrue(scatteredSize > 0, "Deve haver clues espalhadas no mapa");

        int total = handSize + scatteredSize + solutionSize;
        assertTrue(total >= 18, "Número total de cartas parece incorreto");
    }
}
