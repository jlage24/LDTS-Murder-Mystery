package com.t11g04.cluedo.model.game;

import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.elements.Culprit;
import com.t11g04.cluedo.model.game.elements.Player;
import com.t11g04.cluedo.model.game.elements.Wall;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CulpritPathfinderTest {

    @Test
    void culpritMovesCloserToPlayer() {
        Arena arena = new Arena(20, 20, Difficulty.NORMAL);
        arena.setWalls(new ArrayList<>());

        Player player = new Player(1, 1);
        arena.setPlayer(player);

        Position culpritStart = new Position(10, 10);
        Position target = player.getPosition();

        Position next = CulpritPathfinder.getNextStepTowardsPlayer(arena, culpritStart, target);

        int oldDist = Math.abs(culpritStart.getX() - target.getX())
                + Math.abs(culpritStart.getY() - target.getY());
        int newDist = Math.abs(next.getX() - target.getX())
                + Math.abs(next.getY() - target.getY());

        assertTrue(newDist < oldDist || newDist == oldDist,
                "Culprit deve aproximar-se ou manter distância (se bloqueado)");
    }

    @Test
    void pathfinderRespectsWalls() {
        Arena arena = new Arena(10, 10, Difficulty.NORMAL);

        List<Wall> walls = new ArrayList<>();
        for (int x = 3; x <= 6; x++) {
            walls.add(new Wall(x, 5));
        }
        arena.setWalls(walls);

        Player player = new Player(5, 2);
        arena.setPlayer(player);

        Position culpritPos = new Position(5, 8);
        Position next = CulpritPathfinder.getNextStepTowardsPlayer(arena, culpritPos, player.getPosition());

        boolean isWall = false;
        for (Wall wall : walls) {
            if (wall.getPosition().equals(next)) {
                isWall = true;
                break;
            }
        }

        assertFalse(isWall, "Pathfinder não deve retornar uma posição com parede");
    }

    @Test
    void pathfinderStaysInBounds() {
        Arena arena = new Arena(10, 10, Difficulty.NORMAL);
        arena.setWalls(new ArrayList<>());

        Player player = new Player(5, 5);
        arena.setPlayer(player);

        Position corner = new Position(0, 0);
        Position next = CulpritPathfinder.getNextStepTowardsPlayer(arena, corner, player.getPosition());

        assertTrue(next.getX() >= 0 && next.getX() < arena.getWidth(),
                "Next X deve estar dentro dos limites");
        assertTrue(next.getY() >= 0 && next.getY() < arena.getHeight(),
                "Next Y deve estar dentro dos limites");
    }

    @Test
    void culpritReachesPlayerEventually() {
        Arena arena = new Arena(15, 15, Difficulty.NORMAL);
        arena.setWalls(new ArrayList<>());

        Player player = new Player(7, 7);
        arena.setPlayer(player);

        Position culpritPos = new Position(1, 1);

        int steps = 0;
        int maxSteps = 50;

        while (!culpritPos.equals(player.getPosition()) && steps < maxSteps) {
            culpritPos = CulpritPathfinder.getNextStepTowardsPlayer(arena, culpritPos, player.getPosition());
            steps++;
        }

        assertTrue(steps < maxSteps, "Culprit deve alcançar o player em menos de 50 passos");
        assertEquals(player.getPosition(), culpritPos, "Culprit deve chegar à posição do player");
    }

    @Test
    void pathfinderHandlesAdjacentPositions() {
        Arena arena = new Arena(10, 10, Difficulty.NORMAL);
        arena.setWalls(new ArrayList<>());

        Player player = new Player(5, 5);
        arena.setPlayer(player);

        Position culpritPos = new Position(5, 6);
        Position next = CulpritPathfinder.getNextStepTowardsPlayer(arena, culpritPos, player.getPosition());

        int distance = Math.abs(next.getX() - player.getPosition().getX())
                + Math.abs(next.getY() - player.getPosition().getY());

        assertTrue(distance <= 1, "Quando adjacente, deve mover-se para ou ficar ao lado do player");
    }

    @Test
    void pathfinderFindsWayAroundObstacles() {
        Arena arena = new Arena(15, 15, Difficulty.NORMAL);

        List<Wall> walls = new ArrayList<>();
        for (int x = 0; x < 15; x++) {
            if (x != 7) {
                walls.add(new Wall(x, 7));
            }
        }
        arena.setWalls(walls);

        Player player = new Player(7, 3);
        arena.setPlayer(player);

        Position culpritPos = new Position(7, 12);

        int steps = 0;
        int maxSteps = 50;

        while (!culpritPos.equals(player.getPosition()) && steps < maxSteps) {
            Position next = CulpritPathfinder.getNextStepTowardsPlayer(arena, culpritPos, player.getPosition());

            boolean isWall = false;
            for (Wall wall : walls) {
                if (wall.getPosition().equals(next)) {
                    isWall = true;
                    break;
                }
            }
            assertFalse(isWall, "Não deve atravessar paredes no passo " + steps);

            culpritPos = next;
            steps++;
        }

        assertTrue(steps < maxSteps, "Culprit deve encontrar caminho ao redor da parede");
    }

    @Test
    void pathfinderHandlesSamePosition() {
        Arena arena = new Arena(10, 10, Difficulty.NORMAL);
        arena.setWalls(new ArrayList<>());

        Player player = new Player(5, 5);
        arena.setPlayer(player);

        Position culpritPos = new Position(5, 5);
        Position next = CulpritPathfinder.getNextStepTowardsPlayer(arena, culpritPos, player.getPosition());

        assertEquals(culpritPos, next, "Se já está na posição do player, deve ficar no mesmo sítio");
    }
}
