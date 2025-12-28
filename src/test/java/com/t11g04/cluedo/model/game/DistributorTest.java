package com.t11g04.cluedo.model.game;

import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.elements.ClueItem;
import com.t11g04.cluedo.model.game.elements.Player;
import com.t11g04.cluedo.model.game.elements.Wall;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DistributorTest {

    @Test
    void cluesArePlacedOnEmptyCells() {
        Arena arena = new Arena(20, 20, Difficulty.NORMAL);
        arena.setWalls(new ArrayList<>());
        arena.setPlayer(new Player(1, 1));

        MysteryBuilder.configureArena(arena, Difficulty.NORMAL);
        Distributor.scatterClues(arena);

        for (ClueItem clue : arena.getClues()) {
            Position p = clue.getPosition();

            assertTrue(p.getX() >= 0 && p.getX() < arena.getWidth(),
                    "Clue X deve estar dentro dos limites");

            assertTrue(p.getY() >= 0 && p.getY() < arena.getHeight(),
                    "Clue Y deve estar dentro dos limites");

            assertNotEquals(arena.getPlayer().getPosition(), p,
                    "Clue não deve spawnar na posição do jogador");
        }
    }

    @Test
    void cluesDoNotOverlapWithWalls() {
        Arena arena = new Arena(20, 20, Difficulty.NORMAL);

        List<Wall> walls = new ArrayList<>();
        walls.add(new Wall(5, 5));
        walls.add(new Wall(5, 6));
        walls.add(new Wall(10, 10));
        arena.setWalls(walls);

        arena.setPlayer(new Player(1, 1));
        MysteryBuilder.configureArena(arena, Difficulty.NORMAL);
        Distributor.scatterClues(arena);

        for (ClueItem clue : arena.getClues()) {
            Position cluePos = clue.getPosition();
            for (Wall wall : walls) {
                assertNotEquals(wall.getPosition(), cluePos,
                        "Clue não deve estar na mesma posição que uma parede");
            }
        }
    }

    @Test
    void numberOfCluesMatchesScatteredCards() {
        Arena arena = new Arena(20, 20, Difficulty.NORMAL);
        arena.setWalls(new ArrayList<>());
        arena.setPlayer(new Player(1, 1));

        MysteryBuilder.configureArena(arena, Difficulty.NORMAL);
        int expectedClues = arena.getScatteredClues().size();

        Distributor.scatterClues(arena);
        int actualClues = arena.getClues().size();

        assertEquals(expectedClues, actualClues,
                "Número de clues no mapa deve corresponder às scattered cards");
    }

    @Test
    void cluesAreDistributedAcrossMap() {
        Arena arena = new Arena(30, 30, Difficulty.NORMAL);
        arena.setWalls(new ArrayList<>());
        arena.setPlayer(new Player(1, 1));

        MysteryBuilder.configureArena(arena, Difficulty.NORMAL);
        Distributor.scatterClues(arena);

        assertTrue(arena.getClues().size() > 0, "Devem existir clues no mapa");

        if (arena.getClues().size() > 1) {
            Position first = arena.getClues().get(0).getPosition();
            boolean foundDifferent = false;

            for (int i = 1; i < arena.getClues().size(); i++) {
                Position current = arena.getClues().get(i).getPosition();
                if (!current.equals(first)) {
                    foundDifferent = true;
                    break;
                }
            }

            assertTrue(foundDifferent, "Clues devem estar espalhadas, não todas na mesma posição");
        }
    }

    @Test
    void eachClueHasCorrespondingCard() {
        Arena arena = new Arena(20, 20, Difficulty.NORMAL);
        arena.setWalls(new ArrayList<>());
        arena.setPlayer(new Player(1, 1));

        MysteryBuilder.configureArena(arena, Difficulty.NORMAL);
        Distributor.scatterClues(arena);

        for (ClueItem clue : arena.getClues()) {
            assertNotNull(clue.getCard(), "Cada clue deve ter uma Card associada");
            assertNotNull(clue.getCard().getName(), "Card deve ter um nome");
            assertNotNull(clue.getCard().getType(), "Card deve ter um tipo");
        }
    }
}

