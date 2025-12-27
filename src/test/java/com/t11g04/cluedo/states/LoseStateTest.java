package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Solution;
import com.t11g04.cluedo.model.game.items.Room;
import com.t11g04.cluedo.model.game.items.Suspect;
import com.t11g04.cluedo.model.game.items.Weapon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LoseStateTest {
    private LoseState loseState;
    private Solution mockSolution;
    private Game mockGame;
    private GUI mockGUI;

    @BeforeEach
    void setUp() {
        mockSolution = mock(Solution.class);
        when(mockSolution.getMurderer()).thenReturn(Suspect.MISS_SCARLET);
        when(mockSolution.getWeapon()).thenReturn(Weapon.CANDLESTICK);
        when(mockSolution.getScene()).thenReturn(Room.LIBRARY);

        mockGame = mock(Game.class);
        mockGUI = mock(GUI.class);
        loseState = new LoseState(mockSolution);
    }

    @Test
    void testConstructorWithSolution() {
        assertNotNull(loseState);
        assertEquals(mockSolution, loseState.getModel());
    }

    @Test
    void testConstructorWithNullSolution() {
        assertDoesNotThrow(() -> new LoseState(null));
    }

    @Test
    void testStepDrawsLoseScreen() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        loseState.step(mockGame, mockGUI, 100L);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), anyString(), anyString());
    }

    @Test
    void testStepDisplaysSolution() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        loseState.step(mockGame, mockGUI, 100L);

        // Solution should be retrieved and displayed
        verify(mockSolution).getMurderer();
        verify(mockSolution).getWeapon();
        verify(mockSolution).getScene();
    }

    @Test
    void testStepWithEnterKeyReturnsToMenu() throws IOException {
        KeyStroke enterKey = mock(KeyStroke.class);
        when(enterKey.getKeyType()).thenReturn(KeyType.Enter);
        when(mockGUI.getNextAction()).thenReturn(enterKey);

        loseState.step(mockGame, mockGUI, 100L);

        verify(mockGame).setState(any(MenuState.class));
    }

    @Test
    void testStepWithEscapeKeyExits() throws IOException {
        KeyStroke escKey = mock(KeyStroke.class);
        when(escKey.getKeyType()).thenReturn(KeyType.Escape);
        when(mockGUI.getNextAction()).thenReturn(escKey);

        loseState.step(mockGame, mockGUI, 100L);

        verify(mockGame).setState(null);
    }

    @Test
    void testStepWithEOFKeyExits() throws IOException {
        KeyStroke eofKey = mock(KeyStroke.class);
        when(eofKey.getKeyType()).thenReturn(KeyType.EOF);
        when(mockGUI.getNextAction()).thenReturn(eofKey);

        loseState.step(mockGame, mockGUI, 100L);

        verify(mockGame).setState(null);
    }

    @Test
    void testStepWithNoKey() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        loseState.step(mockGame, mockGUI, 100L);

        verify(mockGame, never()).setState(any());
    }

    @Test
    void testStepWithOtherKey() throws IOException {
        KeyStroke otherKey = mock(KeyStroke.class);
        when(otherKey.getKeyType()).thenReturn(KeyType.ArrowDown);
        when(mockGUI.getNextAction()).thenReturn(otherKey);

        loseState.step(mockGame, mockGUI, 100L);

        verify(mockGame, never()).setState(any());
    }

    @Test
    void testMultipleSteps() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        for (int i = 0; i < 30; i++) {
            loseState.step(mockGame, mockGUI, 16L);
        }

        // Should call getMurderer, getWeapon, getScene for each frame
        verify(mockSolution, atLeast(30)).getMurderer();
        verify(mockSolution, atLeast(30)).getWeapon();
        verify(mockSolution, atLeast(30)).getScene();
    }

    @Test
    void testFormatNameWithDifferentSuspects() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        // Test with different suspects to trigger formatName
        when(mockSolution.getMurderer()).thenReturn(Suspect.PROFESSOR_PLUM);
        loseState.step(mockGame, mockGUI, 100L);

        when(mockSolution.getMurderer()).thenReturn(Suspect.COLONEL_MUSTARD);
        loseState.step(mockGame, mockGUI, 100L);

        verify(mockGUI, atLeast(2)).drawText(anyInt(), anyInt(), anyString(), anyString());
    }
}