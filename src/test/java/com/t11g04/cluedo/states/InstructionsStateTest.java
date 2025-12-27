package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Arena;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class InstructionsStateTest {
    private InstructionsState instructionsState;
    private Game mockGame;
    private GUI mockGUI;

    @BeforeEach
    void setUp() {
        mockGame = mock(Game.class);
        mockGUI = mock(GUI.class);
        instructionsState = new InstructionsState();
    }

    @Test
    void testConstructorWithoutArena() {
        assertNotNull(instructionsState);
        assertNull(instructionsState.getModel());
    }

    @Test
    void testConstructorWithArena() {
        Arena mockArena = mock(Arena.class);
        InstructionsState stateWithArena = new InstructionsState(mockArena);

        assertNotNull(stateWithArena);
        assertNull(stateWithArena.getModel());
    }

    @Test
    void testBackToMenuWithEscape() throws IOException {
        KeyStroke escKey = new KeyStroke(KeyType.Escape);
        when(mockGUI.getNextAction()).thenReturn(escKey);

        instructionsState.step(mockGame, mockGUI, 0);

        verify(mockGame).setState(any(MenuState.class));
    }

    @Test
    void testBackToMenuWithEnter() throws IOException {
        KeyStroke enterKey = new KeyStroke(KeyType.Enter);
        when(mockGUI.getNextAction()).thenReturn(enterKey);

        instructionsState.step(mockGame, mockGUI, 0);

        verify(mockGame).setState(any(MenuState.class));
    }

    @Test
    void testBackToGameWithArenaAndEscape() throws IOException {
        Arena mockArena = mock(Arena.class);
        InstructionsState stateWithArena = new InstructionsState(mockArena);

        KeyStroke escKey = new KeyStroke(KeyType.Escape);
        when(mockGUI.getNextAction()).thenReturn(escKey);

        stateWithArena.step(mockGame, mockGUI, 0);

        verify(mockGame).setState(any(GameState.class));
    }

    @Test
    void testBackToGameWithArenaAndEnter() throws IOException {
        Arena mockArena = mock(Arena.class);
        InstructionsState stateWithArena = new InstructionsState(mockArena);

        KeyStroke enterKey = new KeyStroke(KeyType.Enter);
        when(mockGUI.getNextAction()).thenReturn(enterKey);

        stateWithArena.step(mockGame, mockGUI, 0);

        verify(mockGame).setState(any(GameState.class));
    }

    @Test
    void testStepWithEOFKeyClosesGame() throws IOException {
        KeyStroke eofKey = mock(KeyStroke.class);
        when(eofKey.getKeyType()).thenReturn(KeyType.EOF);
        when(mockGUI.getNextAction()).thenReturn(eofKey);

        instructionsState.step(mockGame, mockGUI, 100L);

        verify(mockGame).setState(null);
    }

    @Test
    void testStepWithNoKey() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        instructionsState.step(mockGame, mockGUI, 16L);

        verify(mockGame, never()).setState(any());
    }

    @Test
    void testStepWithOtherKey() throws IOException {
        KeyStroke otherKey = new KeyStroke('a', false, false);
        when(mockGUI.getNextAction()).thenReturn(otherKey);

        instructionsState.step(mockGame, mockGUI, 16L);

        verify(mockGame, never()).setState(any());
    }

    @Test
    void testMultipleSteps() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        for (int i = 0; i < 20; i++) {
            instructionsState.step(mockGame, mockGUI, 16L);
        }

        verify(mockGUI, times(20)).getNextAction();
    }

    @Test
    void testStepCallsViewerDraw() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        instructionsState.step(mockGame, mockGUI, 16L);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), anyString(), anyString());
    }
}