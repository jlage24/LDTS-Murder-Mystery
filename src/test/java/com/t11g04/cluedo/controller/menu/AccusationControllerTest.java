package com.t11g04.cluedo.controller.menu;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.Solution;
import com.t11g04.cluedo.model.game.items.Room;
import com.t11g04.cluedo.model.game.items.Suspect;
import com.t11g04.cluedo.model.game.items.Weapon;
import com.t11g04.cluedo.model.menu.Accusation;
import com.t11g04.cluedo.states.GameState;
import com.t11g04.cluedo.states.LoseState;
import com.t11g04.cluedo.states.WinState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AccusationControllerTest {
    private AccusationController accusationController;
    private Accusation mockAccusation;
    private Arena mockArena;
    private Solution mockSolution;
    private Game mockGame;
    private GUI mockGUI;

    @BeforeEach
    void setUp() {
        mockAccusation = mock(Accusation.class);
        mockArena = mock(Arena.class);
        mockSolution = mock(Solution.class);
        mockGame = mock(Game.class);
        mockGUI = mock(GUI.class);

        when(mockArena.getSolution()).thenReturn(mockSolution);

        accusationController = new AccusationController(mockAccusation, mockArena);
    }

    @Test
    void testConstructor() {
        assertNotNull(accusationController);
        assertEquals(0, accusationController.getActiveRow());
    }

    @Test
    void testGetActiveRowInitialValue() {
        assertEquals(0, accusationController.getActiveRow());
    }

    @Test
    void testStepWithNullKey() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        accusationController.step(mockGame, mockGUI, 16L);

        // Should do nothing
        verify(mockAccusation, never()).nextSuspect();
    }

    @Test
    void testArrowRightChangesActiveRow() throws IOException {
        KeyStroke rightKey = new KeyStroke(KeyType.ArrowRight);
        when(mockGUI.getNextAction()).thenReturn(rightKey);

        accusationController.step(mockGame, mockGUI, 16L);

        assertEquals(1, accusationController.getActiveRow());
    }

    @Test
    void testArrowLeftChangesActiveRow() throws IOException {
        KeyStroke leftKey = new KeyStroke(KeyType.ArrowLeft);
        when(mockGUI.getNextAction()).thenReturn(leftKey);

        accusationController.step(mockGame, mockGUI, 16L);

        assertEquals(2, accusationController.getActiveRow()); // wraps around to 2
    }

    @Test
    void testArrowRightWrapsAround() throws IOException {
        KeyStroke rightKey = new KeyStroke(KeyType.ArrowRight);
        when(mockGUI.getNextAction()).thenReturn(rightKey);

        accusationController.step(mockGame, mockGUI, 16L); // 0 -> 1
        accusationController.step(mockGame, mockGUI, 16L); // 1 -> 2
        accusationController.step(mockGame, mockGUI, 16L); // 2 -> 0

        assertEquals(0, accusationController.getActiveRow());
    }

    @Test
    void testArrowLeftWrapsAround() throws IOException {
        KeyStroke leftKey = new KeyStroke(KeyType.ArrowLeft);
        when(mockGUI.getNextAction()).thenReturn(leftKey);

        accusationController.step(mockGame, mockGUI, 16L); // 0 -> 2
        accusationController.step(mockGame, mockGUI, 16L); // 2 -> 1
        accusationController.step(mockGame, mockGUI, 16L); // 1 -> 0

        assertEquals(0, accusationController.getActiveRow());
    }

    @Test
    void testArrowUpOnSuspectRow() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(new KeyStroke(KeyType.ArrowUp));

        accusationController.step(mockGame, mockGUI, 16L);

        verify(mockAccusation).prevSuspect();
    }

    @Test
    void testArrowDownOnSuspectRow() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(new KeyStroke(KeyType.ArrowDown));

        accusationController.step(mockGame, mockGUI, 16L);

        verify(mockAccusation).nextSuspect();
    }

    @Test
    void testArrowUpOnWeaponRow() throws IOException {
        // First move to weapon row
        when(mockGUI.getNextAction()).thenReturn(new KeyStroke(KeyType.ArrowRight));
        accusationController.step(mockGame, mockGUI, 16L);

        // Now press up
        when(mockGUI.getNextAction()).thenReturn(new KeyStroke(KeyType.ArrowUp));
        accusationController.step(mockGame, mockGUI, 16L);

        verify(mockAccusation).prevWeapon();
    }

    @Test
    void testArrowDownOnWeaponRow() throws IOException {
        // Move to weapon row
        when(mockGUI.getNextAction()).thenReturn(new KeyStroke(KeyType.ArrowRight));
        accusationController.step(mockGame, mockGUI, 16L);

        // Press down
        when(mockGUI.getNextAction()).thenReturn(new KeyStroke(KeyType.ArrowDown));
        accusationController.step(mockGame, mockGUI, 16L);

        verify(mockAccusation).nextWeapon();
    }

    @Test
    void testArrowUpOnRoomRow() throws IOException {
        // Move to room row
        when(mockGUI.getNextAction()).thenReturn(new KeyStroke(KeyType.ArrowRight));
        accusationController.step(mockGame, mockGUI, 16L);
        accusationController.step(mockGame, mockGUI, 16L);

        // Press up
        when(mockGUI.getNextAction()).thenReturn(new KeyStroke(KeyType.ArrowUp));
        accusationController.step(mockGame, mockGUI, 16L);

        verify(mockAccusation).prevRoom();
    }

    @Test
    void testArrowDownOnRoomRow() throws IOException {
        // Move to room row
        when(mockGUI.getNextAction()).thenReturn(new KeyStroke(KeyType.ArrowRight));
        accusationController.step(mockGame, mockGUI, 16L);
        accusationController.step(mockGame, mockGUI, 16L);

        // Press down
        when(mockGUI.getNextAction()).thenReturn(new KeyStroke(KeyType.ArrowDown));
        accusationController.step(mockGame, mockGUI, 16L);

        verify(mockAccusation).nextRoom();
    }

    @Test
    void testEscapeReturnsToGame() throws IOException {
        KeyStroke escKey = new KeyStroke(KeyType.Escape);
        when(mockGUI.getNextAction()).thenReturn(escKey);

        accusationController.step(mockGame, mockGUI, 16L);

        verify(mockGame).setState(any(GameState.class));
    }

    @Test
    void testLowercaseAReturnsToGame() throws IOException {
        KeyStroke aKey = new KeyStroke('a', false, false);
        when(mockGUI.getNextAction()).thenReturn(aKey);

        accusationController.step(mockGame, mockGUI, 16L);

        verify(mockGame).setState(any(GameState.class));
    }

    @Test
    void testUppercaseAReturnsToGame() throws IOException {
        KeyStroke aKey = new KeyStroke('A', false, false);
        when(mockGUI.getNextAction()).thenReturn(aKey);

        accusationController.step(mockGame, mockGUI, 16L);

        verify(mockGame).setState(any(GameState.class));
    }

    @Test
    void testEOFKeyExitsGame() throws IOException {
        KeyStroke eofKey = mock(KeyStroke.class);
        when(eofKey.getKeyType()).thenReturn(KeyType.EOF);
        when(mockGUI.getNextAction()).thenReturn(eofKey);

        accusationController.step(mockGame, mockGUI, 16L);

        verify(mockGame).setState(null);
    }

    @Test
    void testEnterWithCorrectAccusation() throws IOException {
        when(mockAccusation.getSelectedSuspect()).thenReturn(Suspect.MISS_SCARLET);
        when(mockAccusation.getSelectedWeapon()).thenReturn(Weapon.CANDLESTICK);
        when(mockAccusation.getSelectedRoom()).thenReturn(Room.LIBRARY);
        when(mockSolution.check(Suspect.MISS_SCARLET, Weapon.CANDLESTICK, Room.LIBRARY)).thenReturn(true);

        KeyStroke enterKey = new KeyStroke(KeyType.Enter);
        when(mockGUI.getNextAction()).thenReturn(enterKey);

        accusationController.step(mockGame, mockGUI, 16L);

        verify(mockGame).setState(any(WinState.class));
    }

    @Test
    void testEnterWithIncorrectAccusation() throws IOException {
        when(mockAccusation.getSelectedSuspect()).thenReturn(Suspect.MISS_SCARLET);
        when(mockAccusation.getSelectedWeapon()).thenReturn(Weapon.DAGGER);
        when(mockAccusation.getSelectedRoom()).thenReturn(Room.BALLROOM);
        when(mockSolution.check(Suspect.MISS_SCARLET, Weapon.DAGGER, Room.BALLROOM)).thenReturn(false);

        KeyStroke enterKey = new KeyStroke(KeyType.Enter);
        when(mockGUI.getNextAction()).thenReturn(enterKey);

        accusationController.step(mockGame, mockGUI, 16L);

        verify(mockGame).setState(any(LoseState.class));
    }

    @Test
    void testMultipleNavigationCommands() throws IOException {
        // Navigate through all selections
        when(mockGUI.getNextAction())
                .thenReturn(new KeyStroke(KeyType.ArrowDown))
                .thenReturn(new KeyStroke(KeyType.ArrowRight))
                .thenReturn(new KeyStroke(KeyType.ArrowDown))
                .thenReturn(new KeyStroke(KeyType.ArrowRight))
                .thenReturn(new KeyStroke(KeyType.ArrowDown));

        accusationController.step(mockGame, mockGUI, 16L);
        accusationController.step(mockGame, mockGUI, 16L);
        accusationController.step(mockGame, mockGUI, 16L);
        accusationController.step(mockGame, mockGUI, 16L);
        accusationController.step(mockGame, mockGUI, 16L);

        verify(mockAccusation).nextSuspect();
        verify(mockAccusation).nextWeapon();
        verify(mockAccusation).nextRoom();
        assertEquals(2, accusationController.getActiveRow());
    }

    @Test
    void testStepWithOtherCharacter() throws IOException {
        KeyStroke otherKey = new KeyStroke('z', false, false);
        when(mockGUI.getNextAction()).thenReturn(otherKey);

        accusationController.step(mockGame, mockGUI, 16L);

        verify(mockGame, never()).setState(any());
        verify(mockAccusation, never()).nextSuspect();
    }
}
