package com.t11g04.cluedo.model.game.elements;

import com.t11g04.cluedo.model.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    @Test
    void playerHasInitialPosition() {
        Player player = new Player(5, 5);

        assertEquals(5, player.getPosition().getX());
        assertEquals(5, player.getPosition().getY());
    }

    @Test
    void setPositionUpdatesLocation() {
        Player player = new Player(0, 0);
        player.setPosition(new Position(10, 15));

        assertEquals(10, player.getPosition().getX());
        assertEquals(15, player.getPosition().getY());
    }
}
