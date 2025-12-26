package com.t11g04.cluedo.model.game.elements;

import com.t11g04.cluedo.model.Position;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PotionTest {
    @Test
    void testPotionCreation() {
        Potion potion = new Potion(new Position(5, 5));
        assertNotNull(potion);
        assertEquals(new Position(5, 5), potion.getPosition());
    }

    @Test
    void testIsAtPosition() {
        Potion potion = new Potion(new Position(5, 5));
        assertTrue(potion.isAt(new Position(5, 5)));
        assertFalse(potion.isAt(new Position(6, 6)));
    }

    @Test
    void testGetPosition() {
        Position pos = new Position(10, 15);
        Potion potion = new Potion(pos);
        assertEquals(pos, potion.getPosition());
    }
}
