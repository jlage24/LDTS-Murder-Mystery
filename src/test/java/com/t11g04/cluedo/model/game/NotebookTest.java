package com.t11g04.cluedo.model.game;

import com.t11g04.cluedo.model.game.items.Card;
import com.t11g04.cluedo.model.game.items.Suspect;
import com.t11g04.cluedo.model.game.items.Weapon;
import com.t11g04.cluedo.model.game.items.Room;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotebookTest {
    private Notebook notebook;

    @BeforeEach
    void setUp() {
        notebook = new Notebook();
    }

    @Test
    void addCardAndCheckSeen() {
        Card card = new Card(Suspect.MISS_SCARLET);
        notebook.addCard(card);

        assertTrue(notebook.hasSeen(card));
    }

    @Test
    void cardNotSeenInitially() {
        Card card = new Card(Weapon.ROPE);

        assertFalse(notebook.hasSeen(card));
    }

    @Test
    void addMultipleDifferentCards() {
        Card card1 = new Card(Suspect.MRS_PEACOCK);
        Card card2 = new Card(Weapon.WRENCH);
        Card card3 = new Card(Room.LIBRARY);

        notebook.addCard(card1);
        notebook.addCard(card2);
        notebook.addCard(card3);

        assertTrue(notebook.hasSeen(card1));
        assertTrue(notebook.hasSeen(card2));
        assertTrue(notebook.hasSeen(card3));
    }

    @Test
    void checkUnseenCard() {
        Card seenCard = new Card(Suspect.COLONEL_MUSTARD);
        Card unseenCard = new Card(Suspect.MR_GREEN);

        notebook.addCard(seenCard);

        assertTrue(notebook.hasSeen(seenCard));
        assertFalse(notebook.hasSeen(unseenCard));
    }
}