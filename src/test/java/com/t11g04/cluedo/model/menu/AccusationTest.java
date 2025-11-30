package com.t11g04.cluedo.model.menu;

import com.t11g04.cluedo.model.game.items.Room;
import com.t11g04.cluedo.model.game.items.Suspect;
import com.t11g04.cluedo.model.game.items.Weapon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccusationTest {
    private Accusation accusation;

    @BeforeEach
    void setUp() {
        accusation = new Accusation();
    }

    @Test
    void initialSelectionNotNull() {
        assertNotNull(accusation.getSelectedSuspect());
        assertNotNull(accusation.getSelectedWeapon());
        assertNotNull(accusation.getSelectedRoom());
    }

    @Test
    void nextSuspectChangesSelection() {
        Suspect first = accusation.getSelectedSuspect();
        accusation.nextSuspect();
        Suspect second = accusation.getSelectedSuspect();

        assertNotEquals(first, second);
    }

    @Test
    void prevSuspectChangesSelection() {
        Suspect first = accusation.getSelectedSuspect();
        accusation.prevSuspect();
        Suspect second = accusation.getSelectedSuspect();

        assertNotEquals(first, second);
    }

    @Test
    void cycleThroughAllSuspects() {
        int totalSuspects = Suspect.values().length;
        Suspect initial = accusation.getSelectedSuspect();

        for (int i = 0; i < totalSuspects; i++) {
            accusation.nextSuspect();
        }

        assertEquals(initial, accusation.getSelectedSuspect());
    }

    @Test
    void nextWeaponWorks() {
        Weapon first = accusation.getSelectedWeapon();
        accusation.nextWeapon();

        assertNotEquals(first, accusation.getSelectedWeapon());
    }

    @Test
    void prevWeaponWorks() {
        Weapon first = accusation.getSelectedWeapon();
        accusation.prevWeapon();

        assertNotEquals(first, accusation.getSelectedWeapon());
    }

    @Test
    void nextRoomWorks() {
        Room first = accusation.getSelectedRoom();
        accusation.nextRoom();

        assertNotEquals(first, accusation.getSelectedRoom());
    }

    @Test
    void prevRoomWorks() {
        Room first = accusation.getSelectedRoom();
        accusation.prevRoom();

        assertNotEquals(first, accusation.getSelectedRoom());
    }
}
