package com.t11g04.cluedo.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void getLeft() {
        assertEquals(4, new Position(5, 5).getLeft().getX());
    }

    @Test
    void getRight() {
        assertEquals(6, new Position(5, 5).getRight().getX());
    }

    @Test
    void getUp() {
        assertEquals(4, new Position(5, 5).getUp().getY());
    }

    @Test
    void getDown() {
        assertEquals(6, new Position(5, 5).getDown().getY());
    }
}
