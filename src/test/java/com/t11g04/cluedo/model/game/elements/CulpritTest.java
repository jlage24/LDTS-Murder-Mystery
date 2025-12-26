package com.t11g04.cluedo.model.game.elements;

import com.t11g04.cluedo.model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CulpritTest {
    private Culprit culprit;

    @BeforeEach
    void setUp() {
        culprit = new Culprit(10, 10, 3);
    }

    @Test
    void testCulpritInitialization() {
        assertEquals(new Position(10, 10), culprit.getPosition());
        assertEquals(3, culprit.getMoveCooldown());
    }

    @Test
    void testCulpritMovement() {
        Position newPos = new Position(11, 10);
        culprit.setPosition(newPos);
        assertEquals(newPos, culprit.getPosition());
    }

    @Test
    void testShouldMoveAfterCooldown() {
        assertFalse(culprit.shouldMove());
        assertFalse(culprit.shouldMove());
        assertTrue(culprit.shouldMove());
        assertFalse(culprit.shouldMove());
    }

    @Test
    void testSetMoveCooldown() {
        culprit.setMoveCooldown(5);
        assertEquals(5, culprit.getMoveCooldown());
    }

    @Test
    void testGetSymbol() {
        assertEquals('C', culprit.getSymbol());
    }
}

