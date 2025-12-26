package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.io.IOException;
import static org.mockito.Mockito.*;

public class InstructionsStateTest {
    private InstructionsState state;
    private Game game;
    private GUI gui;

    @BeforeEach
    void setUp() {
        state = new InstructionsState();
        game = Mockito.mock(Game.class);
        gui = Mockito.mock(GUI.class);
    }

    @Test
    void testBackToMenuWithEscape() throws IOException {
        when(gui.getNextAction()).thenReturn(new KeyStroke(KeyType.Escape));
        state.step(game, gui, 0);
        verify(game, times(1)).setState(any());
    }

    @Test
    void testBackToMenuWithEnter() throws IOException {
        when(gui.getNextAction()).thenReturn(new KeyStroke(KeyType.Enter));
        state.step(game, gui, 0);
        verify(game, times(1)).setState(any());
    }
}
