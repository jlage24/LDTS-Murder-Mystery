package com.t11g04.cluedo.model.game;

import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.elements.Player;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class ArenaPotionTest {

    @Test
    void potionOnlySpawnsInHardMode() {
        Arena hard = new Arena(15, 15, Difficulty.HARD);
        hard.setWalls(new ArrayList<>());
        hard.setPlayer(new Player(1, 1));

        Arena normal = new Arena(15, 15, Difficulty.NORMAL);
        normal.setWalls(new ArrayList<>());
        normal.setPlayer(new Player(1, 1));

        for (int i = 0; i < 40; i++) {
            hard.onPlayerMoved();
            normal.onPlayerMoved();
        }

        assertTrue(hard.hasPotionOnMap(), "Poção deve aparecer em HARD após 30 passos");
        assertFalse(normal.hasPotionOnMap(), "Poção NÃO deve aparecer em NORMAL");
    }

    @Test
    void potionSpawnsAfterThirtySteps() {
        Arena arena = new Arena(15, 15, Difficulty.HARD);
        arena.setWalls(new ArrayList<>());
        arena.setPlayer(new Player(1, 1));

        for (int i = 0; i < 29; i++) {
            arena.onPlayerMoved();
        }
        assertFalse(arena.hasPotionOnMap(), "Poção não deve estar no mapa antes de 30 passos");

        arena.onPlayerMoved();
        assertTrue(arena.hasPotionOnMap(), "Poção deve spawnar no passo 30");
    }

    @Test
    void potionIsWithinMapBounds() {
        Arena arena = new Arena(15, 15, Difficulty.HARD);
        arena.setWalls(new ArrayList<>());
        arena.setPlayer(new Player(5, 5));

        for (int i = 0; i < 30; i++) {
            arena.onPlayerMoved();
        }

        assertTrue(arena.hasPotionOnMap());
        Position pos = arena.getPotion().getPosition();

        assertTrue(pos.getX() >= 0 && pos.getX() < arena.getWidth(),
                "Poção X deve estar dentro dos limites");
        assertTrue(pos.getY() >= 0 && pos.getY() < arena.getHeight(),
                "Poção Y deve estar dentro dos limites");
    }

    @Test
    void collectingPotionActivatesEffect() {
        Arena arena = new Arena(15, 15, Difficulty.HARD);
        arena.setWalls(new ArrayList<>());
        Player player = new Player(5, 5);
        arena.setPlayer(player);

        for (int i = 0; i < 30; i++) {
            arena.onPlayerMoved();
        }

        assertTrue(arena.hasPotionOnMap());
        assertFalse(arena.isPotionEffectActive(), "Efeito não deve estar ativo antes de apanhar");

        player.setPosition(arena.getPotion().getPosition());
        arena.onPlayerMoved();

        assertFalse(arena.hasPotionOnMap(), "Poção deve desaparecer após ser apanhada");
        assertTrue(arena.isPotionEffectActive(), "Efeito deve estar ativo após apanhar");
    }

    @Test
    void culpritMovesNormallyWithoutEffect() {
        Arena arena = new Arena(15, 15, Difficulty.HARD);
        arena.setWalls(new ArrayList<>());
        arena.setPlayer(new Player(5, 5));

        for (int i = 0; i < 10; i++) {
            assertTrue(arena.culpritShouldMoveNow(),
                    "Culprit deve mover sempre quando não há efeito ativo");
            arena.onPlayerMoved();
        }
    }

    @Test
    void potionEffectLastsThirtySteps() {
        Arena arena = new Arena(15, 15, Difficulty.HARD);
        arena.setWalls(new ArrayList<>());
        Player player = new Player(5, 5);
        arena.setPlayer(player);

        for (int i = 0; i < 30; i++) arena.onPlayerMoved();
        player.setPosition(arena.getPotion().getPosition());
        arena.onPlayerMoved();

        assertTrue(arena.isPotionEffectActive(), "Efeito deve estar ativo após apanhar");

        for (int i = 0; i < 35; i++) {
            arena.onPlayerMoved();
        }

        assertFalse(arena.isPotionEffectActive(),
                "Efeito deve ter terminado após 35 passos (esperado ~30)");
    }

    @Test
    void newPotionSpawnsAfterEffectEnds() {
        Arena arena = new Arena(20, 20, Difficulty.HARD);
        arena.setWalls(new ArrayList<>());
        Player player = new Player(5, 5);
        arena.setPlayer(player);

        for (int i = 0; i < 30; i++) arena.onPlayerMoved();
        assertTrue(arena.hasPotionOnMap());

        player.setPosition(arena.getPotion().getPosition());
        arena.onPlayerMoved();
        assertFalse(arena.hasPotionOnMap());
        assertTrue(arena.isPotionEffectActive());

        for (int i = 0; i < 65; i++) {
            arena.onPlayerMoved();
        }

        assertTrue(arena.hasPotionOnMap(),
                "Nova poção deve spawnar após efeito terminar + 30 passos");
    }

    @Test
    void culpritMovesSlowerDuringPotionEffect() {
        Arena arena = new Arena(15, 15, Difficulty.HARD);
        arena.setWalls(new ArrayList<>());
        Player player = new Player(5, 5);
        arena.setPlayer(player);

        for (int i = 0; i < 30; i++) arena.onPlayerMoved();
        player.setPosition(arena.getPotion().getPosition());
        arena.onPlayerMoved();

        int shouldMoveCount = 0;
        for (int i = 0; i < 30; i++) {
            if (arena.culpritShouldMoveNow()) {
                shouldMoveCount++;
            }
            arena.onPlayerMoved();
        }

        assertTrue(shouldMoveCount >= 12 && shouldMoveCount <= 18,
                "Culprit deve mover aproximadamente metade das vezes durante efeito. Moveu: " + shouldMoveCount);
    }


}

