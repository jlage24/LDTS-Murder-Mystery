package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.Notebook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class NotebookStateTest {
    private NotebookState notebookState;
    private Notebook mockNotebook;
    private Arena mockArena;
    private Game mockGame;
    private GUI mockGUI;

    @BeforeEach
    void setUp() {
        mockNotebook = mock(Notebook.class);
        mockGame = mock(Game.class);
        mockGUI = mock(GUI.class);
        notebookState = new NotebookState(mockNotebook, mockArena);
    }

    @Test
    void testConstructorCreatesNotebookState() {
        assertNotNull(notebookState);
        assertEquals(mockNotebook, notebookState.getModel());
    }

    @Test
    void testGetModelReturnsCorrectNotebook() {
        assertEquals(mockNotebook, notebookState.getModel());
    }

    @Test
    void testStepWithNoKey() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        assertDoesNotThrow(() -> notebookState.step(mockGame, mockGUI, 16L));
    }

    @Test
    void testStepWithEOFKeyClosesGame() throws IOException {
        KeyStroke eofKey = mock(KeyStroke.class);
        when(eofKey.getKeyType()).thenReturn(KeyType.EOF);
        when(mockGUI.getNextAction()).thenReturn(eofKey);

        notebookState.step(mockGame, mockGUI, 100L);

        verify(mockGame).setState(null);
    }

    @Test
    void testStepWithNormalKey() throws IOException {
        KeyStroke normalKey = mock(KeyStroke.class);
        when(normalKey.getKeyType()).thenReturn(KeyType.ArrowLeft);
        when(mockGUI.getNextAction()).thenReturn(normalKey);

        assertDoesNotThrow(() -> notebookState.step(mockGame, mockGUI, 16L));
    }

    @Test
    void testMultipleSteps() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        for (int i = 0; i < 10; i++) {
            notebookState.step(mockGame, mockGUI, 16L);
        }

        verify(mockGUI, times(10)).getNextAction();
    }

    @Test
    void testStepWithZeroTime() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        assertDoesNotThrow(() -> notebookState.step(mockGame, mockGUI, 0L));
    }

    @Test
    void testStepWithNegativeTime() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        assertDoesNotThrow(() -> notebookState.step(mockGame, mockGUI, -100L));
    }

    @Test
    void testHandleWindowCloseDoesNotAffectNormalKeys() throws IOException {
        KeyStroke normalKey = mock(KeyStroke.class);
        when(normalKey.getKeyType()).thenReturn(KeyType.Character);
        when(mockGUI.getNextAction()).thenReturn(normalKey);

        notebookState.step(mockGame, mockGUI, 100L);

        verify(mockGame, never()).setState(null);
    }
}