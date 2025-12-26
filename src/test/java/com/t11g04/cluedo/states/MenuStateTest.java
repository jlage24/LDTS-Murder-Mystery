package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.menu.Menu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MenuStateTest {
    private MenuState menuState;
    private Menu mockMenu;
    private Game mockGame;
    private GUI mockGUI;

    @BeforeEach
    void setUp() {
        mockMenu = mock(Menu.class);
        mockGame = mock(Game.class);
        mockGUI = mock(GUI.class);
        menuState = new MenuState(mockMenu);
    }

    @Test
    void testConstructorInitializesMenu() {
        assertNotNull(menuState);
        assertEquals(mockMenu, menuState.getModel());
    }

    @Test
    void testGetModelReturnsCorrectMenu() {
        assertEquals(mockMenu, menuState.getModel());
    }

    @Test
    void testStepWithNoKey() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        menuState.step(mockGame, mockGUI, 100L);

        verify(mockGUI).getNextAction();
    }

    @Test
    void testStepWithNormalKey() throws IOException {
        KeyStroke mockKey = mock(KeyStroke.class);
        when(mockKey.getKeyType()).thenReturn(KeyType.ArrowDown);
        when(mockGUI.getNextAction()).thenReturn(mockKey);

        menuState.step(mockGame, mockGUI, 100L);

        verify(mockGUI).getNextAction();
    }

    @Test
    void testStepWithEOFKeyClosesGame() throws IOException {
        KeyStroke eofKey = mock(KeyStroke.class);
        when(eofKey.getKeyType()).thenReturn(KeyType.EOF);
        when(mockGUI.getNextAction()).thenReturn(eofKey);

        menuState.step(mockGame, mockGUI, 100L);

        verify(mockGame).setState(null);
    }

    @Test
    void testStepWithZeroTime() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        assertDoesNotThrow(() -> menuState.step(mockGame, mockGUI, 0L));
    }

    @Test
    void testStepWithNegativeTime() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        assertDoesNotThrow(() -> menuState.step(mockGame, mockGUI, -10L));
    }

    @Test
    void testStepWithVeryLargeTime() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        assertDoesNotThrow(() -> menuState.step(mockGame, mockGUI, Long.MAX_VALUE));
    }

    @Test
    void testMultipleStepCalls() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        for (int i = 0; i < 10; i++) {
            menuState.step(mockGame, mockGUI, 16L);
        }

        verify(mockGUI, times(10)).getNextAction();
    }

    @Test
    void testHandleWindowCloseWithNullKey() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        menuState.step(mockGame, mockGUI, 100L);

        verify(mockGame, never()).setState(null);
    }

    @Test
    void testHandleWindowCloseWithNonEOFKey() throws IOException {
        KeyStroke normalKey = mock(KeyStroke.class);
        when(normalKey.getKeyType()).thenReturn(KeyType.Character);
        when(mockGUI.getNextAction()).thenReturn(normalKey);

        menuState.step(mockGame, mockGUI, 100L);

        verify(mockGame, never()).setState(null);
    }
}