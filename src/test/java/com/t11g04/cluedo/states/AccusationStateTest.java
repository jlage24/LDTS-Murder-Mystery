package com.t11g04.cluedo.states;

import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.menu.Accusation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AccusationStateTest {
    private AccusationState accusationState;
    private Accusation mockAccusation;
    private Arena mockArena;
    private Game mockGame;
    private GUI mockGUI;

    @BeforeEach
    void setUp() {
        mockAccusation = mock(Accusation.class);
        mockArena = mock(Arena.class);
        mockGame = mock(Game.class);
        mockGUI = mock(GUI.class);

        // Mock the Accusation to return valid values to prevent NPE
        when(mockAccusation.getSelectedSuspect()).thenReturn(com.t11g04.cluedo.model.game.items.Suspect.MISS_SCARLET);
        when(mockAccusation.getSelectedWeapon()).thenReturn(com.t11g04.cluedo.model.game.items.Weapon.CANDLESTICK);
        when(mockAccusation.getSelectedRoom()).thenReturn(com.t11g04.cluedo.model.game.items.Room.LIBRARY);

        accusationState = new AccusationState(mockAccusation, mockArena);
    }

    @Test
    void testConstructor() {
        assertNotNull(accusationState);
        assertEquals(mockAccusation, accusationState.getModel());
    }

    @Test
    void testConstructorWithNullAccusation() {
        assertDoesNotThrow(() -> new AccusationState(null, mockArena));
    }

    @Test
    void testConstructorWithNullArena() {
        assertDoesNotThrow(() -> new AccusationState(mockAccusation, null));
    }

    @Test
    void testConstructorWithBothNull() {
        assertDoesNotThrow(() -> new AccusationState(null, null));
    }

    @Test
    void testGetModelReturnsCorrectAccusation() {
        assertEquals(mockAccusation, accusationState.getModel());
    }

    @Test
    void testStepCallsViewerDraw() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        accusationState.step(mockGame, mockGUI, 16L);

        // Viewer should be called to draw
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), anyString(), anyString());
    }

    @Test
    void testStepCallsController() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        accusationState.step(mockGame, mockGUI, 16L);

        // Controller step should be invoked
        verify(mockGUI, atLeastOnce()).getNextAction();
    }

    @Test
    void testMultipleSteps() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        for (int i = 0; i < 20; i++) {
            accusationState.step(mockGame, mockGUI, 16L);
        }

        verify(mockGUI, atLeast(20)).getNextAction();
    }

    @Test
    void testStepWithVaryingTimes() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        accusationState.step(mockGame, mockGUI, 10L);
        accusationState.step(mockGame, mockGUI, 16L);
        accusationState.step(mockGame, mockGUI, 33L);
        accusationState.step(mockGame, mockGUI, 50L);

        verify(mockGUI, times(4)).getNextAction();
    }

    @Test
    void testStepWithZeroTime() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        assertDoesNotThrow(() -> accusationState.step(mockGame, mockGUI, 0L));
    }

    @Test
    void testStepWithNegativeTime() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        assertDoesNotThrow(() -> accusationState.step(mockGame, mockGUI, -100L));
    }

    @Test
    void testStepWithMaxTime() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        assertDoesNotThrow(() -> accusationState.step(mockGame, mockGUI, Long.MAX_VALUE));
    }
}