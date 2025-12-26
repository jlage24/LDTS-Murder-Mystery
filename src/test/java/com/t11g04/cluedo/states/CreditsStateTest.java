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


public class CreditsStateTest {
    private CreditsState creditsState;
    private Game mockGame;
    private GUI mockGUI;

    @BeforeEach
    void setUp() {
        mockGame = mock(Game.class);
        mockGUI = mock(GUI.class);
        creditsState = new CreditsState();
    }

    @Test
    void testConstructor() {
        assertNotNull(creditsState);
        assertNull(creditsState.getModel());
    }

    @Test
    void testBackToMenuWithEscape() throws IOException {
        KeyStroke escKey = new KeyStroke(KeyType.Escape);
        when(mockGUI.getNextAction()).thenReturn(escKey);

        creditsState.step(mockGame, mockGUI, 0);

        verify(mockGame).setState(any(MenuState.class));
    }

    @Test
    void testBackToMenuWithEnter() throws IOException {
        KeyStroke enterKey = new KeyStroke(KeyType.Enter);
        when(mockGUI.getNextAction()).thenReturn(enterKey);

        creditsState.step(mockGame, mockGUI, 0);

        verify(mockGame).setState(any(MenuState.class));
    }

    @Test
    void testStepWithEOFKeyClosesGame() throws IOException {
        KeyStroke eofKey = mock(KeyStroke.class);
        when(eofKey.getKeyType()).thenReturn(KeyType.EOF);
        when(mockGUI.getNextAction()).thenReturn(eofKey);

        creditsState.step(mockGame, mockGUI, 100L);

        verify(mockGame).setState(null);
    }

    @Test
    void testStepWithNoKey() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        creditsState.step(mockGame, mockGUI, 16L);

        verify(mockGame, never()).setState(any());
    }

    @Test
    void testStepWithOtherKey() throws IOException {
        KeyStroke otherKey = new KeyStroke(KeyType.ArrowDown);
        when(mockGUI.getNextAction()).thenReturn(otherKey);

        creditsState.step(mockGame, mockGUI, 16L);

        verify(mockGame, never()).setState(any());
    }

    @Test
    void testMultipleSteps() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        // Test scrolling animation doesn't break
        for (int i = 0; i < 100; i++) {
            creditsState.step(mockGame, mockGUI, 16L);
        }

        verify(mockGUI, times(100)).getNextAction();
    }

    @Test
    void testStepWithVaryingTimes() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        // Test with different frame times
        creditsState.step(mockGame, mockGUI, 5L);
        creditsState.step(mockGame, mockGUI, 16L);
        creditsState.step(mockGame, mockGUI, 33L);
        creditsState.step(mockGame, mockGUI, 100L);

        verify(mockGUI, times(4)).getNextAction();
    }

    @Test
    void testStepCallsViewerDraw() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        creditsState.step(mockGame, mockGUI, 16L);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), anyString(), anyString());
    }
}

