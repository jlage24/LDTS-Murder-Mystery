package com.t11g04.cluedo.model.game.elements;

import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.items.Card;
import com.t11g04.cluedo.model.game.items.Suspect;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClueItemTest {
    @Test
    void testClueItemCreation() {
        Card card = new Card(Suspect.values()[0]);
        ClueItem clue = new ClueItem(5, 5, card);
        assertNotNull(clue);
        assertEquals(new Position(5, 5), clue.getPosition());
    }

    @Test
    void testGetCard() {
        Card card = new Card(Suspect.values()[0]);
        ClueItem clue = new ClueItem(5, 5, card);
        assertEquals(card, clue.getCard());
    }

    @Test
    void testSetPosition() {
        Card card = new Card(Suspect.values()[0]);
        ClueItem clue = new ClueItem(5, 5, card);
        Position newPos = new Position(10, 10);
        clue.setPosition(newPos);
        assertEquals(newPos, clue.getPosition());
    }
}
