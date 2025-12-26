package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class WinStateTest {
    private WinState winState;
    private Game mockGame;
    private GUI mockGUI;

    @BeforeEach
    void setUp() {
        mockGame = mock(Game.class);
        mockGUI = mock(GUI.class);
        winState = new WinState();
    }

    @Test
    void testConstructor() {
        assertNotNull(winState);
        assertNull(winState.getModel());
    }

    @Test
    void testStepDrawsWinScreen() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        winState.step(mockGame, mockGUI, 100L);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), anyString(), anyString());
    }

    @Test
    void testStepWithEnterKeyReturnsToMenu() throws IOException {
        KeyStroke enterKey = mock(KeyStroke.class);
        when(enterKey.getKeyType()).thenReturn(KeyType.Enter);
        when(mockGUI.getNextAction()).thenReturn(enterKey);

        winState.step(mockGame, mockGUI, 100L);

        verify(mockGame).setState(any(MenuState.class));
    }

    @Test
    void testStepWithEscapeKeyExits() throws IOException {
        KeyStroke escKey = mock(KeyStroke.class);
        when(escKey.getKeyType()).thenReturn(KeyType.Escape);
        when(mockGUI.getNextAction()).thenReturn(escKey);

        winState.step(mockGame, mockGUI, 100L);

        verify(mockGame).setState(null);
    }

    @Test
    void testStepWithEOFKeyExits() throws IOException {
        KeyStroke eofKey = mock(KeyStroke.class);
        when(eofKey.getKeyType()).thenReturn(KeyType.EOF);
        when(mockGUI.getNextAction()).thenReturn(eofKey);

        winState.step(mockGame, mockGUI, 100L);

        verify(mockGame).setState(null);
    }

    @Test
    void testStepWithNoKey() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        winState.step(mockGame, mockGUI, 100L);

        verify(mockGame, never()).setState(any());
    }

    @Test
    void testStepWithOtherKey() throws IOException {
        KeyStroke otherKey = mock(KeyStroke.class);
        when(otherKey.getKeyType()).thenReturn(KeyType.Character);
        when(mockGUI.getNextAction()).thenReturn(otherKey);

        winState.step(mockGame, mockGUI, 100L);

        verify(mockGame, never()).setState(any());
    }

    @Test
    void testMultipleSteps() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        for (int i = 0; i < 50; i++) {
            winState.step(mockGame, mockGUI, 16L);
        }

        verify(mockGUI, atLeast(50)).drawText(anyInt(), anyInt(), anyString(), anyString());
    }
}