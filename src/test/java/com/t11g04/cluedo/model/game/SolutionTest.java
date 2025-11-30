package com.t11g04.cluedo.model.game;

import com.t11g04.cluedo.model.game.items.Room;
import com.t11g04.cluedo.model.game.items.Suspect;
import com.t11g04.cluedo.model.game.items.Weapon;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

    @Test
    void checkCorrectAccusation() {
        Solution solution = new Solution(
                Suspect.COLONEL_MUSTARD,
                Weapon.DAGGER,
                Room.KITCHEN
        );

        assertTrue(solution.check(
                Suspect.COLONEL_MUSTARD,
                Weapon.DAGGER,
                Room.KITCHEN
        ));
    }

    @Test
    void checkWrongSuspect() {
        Solution solution = new Solution(
                Suspect.COLONEL_MUSTARD,
                Weapon.DAGGER,
                Room.KITCHEN
        );

        assertFalse(solution.check(
                Suspect.MISS_SCARLET,
                Weapon.DAGGER,
                Room.KITCHEN
        ));
    }

    @Test
    void checkWrongWeapon() {
        Solution solution = new Solution(
                Suspect.COLONEL_MUSTARD,
                Weapon.DAGGER,
                Room.KITCHEN
        );

        assertFalse(solution.check(
                Suspect.COLONEL_MUSTARD,
                Weapon.ROPE,
                Room.KITCHEN
        ));
    }

    @Test
    void checkAllWrong() {
        Solution solution = new Solution(
                Suspect.COLONEL_MUSTARD,
                Weapon.DAGGER,
                Room.KITCHEN
        );

        assertFalse(solution.check(
                Suspect.MISS_SCARLET,
                Weapon.ROPE,
                Room.LIBRARY
        ));
    }

    @Test
    void testGetters() {
        Solution solution = new Solution(
                Suspect.PROFESSOR_PLUM,
                Weapon.CANDLESTICK,
                Room.BALLROOM
        );

        assertEquals(Suspect.PROFESSOR_PLUM, solution.getMurderer());
        assertEquals(Weapon.CANDLESTICK, solution.getWeapon());
        assertEquals(Room.BALLROOM, solution.getScene());
    }
}
