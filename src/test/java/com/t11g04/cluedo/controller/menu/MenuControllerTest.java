package com.t11g04.cluedo.controller.menu;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.model.game.Difficulty;
import com.t11g04.cluedo.model.menu.Menu;
import com.t11g04.cluedo.states.CreditsState;
import com.t11g04.cluedo.states.GameState;
import com.t11g04.cluedo.states.InstructionsState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MenuControllerTest {
    private MenuController menuController;
    private Menu mockMenu;
    private Game mockGame;

    @BeforeEach
    void setUp() {
        mockMenu = mock(Menu.class);
        mockGame = mock(Game.class);
        menuController = new MenuController(mockMenu);
    }

    @Test
    void testConstructor() {
        assertNotNull(menuController);
    }

    @Test
    void testStepWithNullKey() throws IOException {
        menuController.step(mockGame, null, 16L);

        // Should do nothing with null key
        verify(mockMenu, never()).nextEntry();
        verify(mockMenu, never()).previousEntry();
    }

    @Test
    void testStepWithArrowUp() throws IOException {
        KeyStroke upKey = new KeyStroke(KeyType.ArrowUp);

        menuController.step(mockGame, upKey, 16L);

        verify(mockMenu).previousEntry();
    }

    @Test
    void testStepWithArrowDown() throws IOException {
        KeyStroke downKey = new KeyStroke(KeyType.ArrowDown);

        menuController.step(mockGame, downKey, 16L);

        verify(mockMenu).nextEntry();
    }

    @Test
    void testMultipleArrowUpPresses() throws IOException {
        KeyStroke upKey = new KeyStroke(KeyType.ArrowUp);

        menuController.step(mockGame, upKey, 16L);
        menuController.step(mockGame, upKey, 16L);
        menuController.step(mockGame, upKey, 16L);

        verify(mockMenu, times(3)).previousEntry();
    }

    @Test
    void testMultipleArrowDownPresses() throws IOException {
        KeyStroke downKey = new KeyStroke(KeyType.ArrowDown);

        menuController.step(mockGame, downKey, 16L);
        menuController.step(mockGame, downKey, 16L);

        verify(mockMenu, times(2)).nextEntry();
    }

    @Test
    void testEnterOnPlayOption() throws IOException {
        when(mockMenu.isSelected(0)).thenReturn(true);
        when(mockMenu.isSelected(1)).thenReturn(false);
        when(mockMenu.isSelected(2)).thenReturn(false);
        when(mockMenu.isSelected(3)).thenReturn(false);
        when(mockMenu.isSelected(4)).thenReturn(false);
        when(mockMenu.getSelectedDifficulty()).thenReturn(Difficulty.EASY);

        KeyStroke enterKey = new KeyStroke(KeyType.Enter);

        menuController.step(mockGame, enterKey, 16L);

        // Should transition to GameState
        verify(mockGame).setState(any(GameState.class));
    }

    @Test
    void testEnterOnInstructionsOption() throws IOException {
        when(mockMenu.isSelected(0)).thenReturn(false);
        when(mockMenu.isSelected(1)).thenReturn(true);
        when(mockMenu.isSelected(2)).thenReturn(false);
        when(mockMenu.isSelected(3)).thenReturn(false);
        when(mockMenu.isSelected(4)).thenReturn(false);

        KeyStroke enterKey = new KeyStroke(KeyType.Enter);

        menuController.step(mockGame, enterKey, 16L);

        verify(mockGame).setState(any(InstructionsState.class));
    }

    @Test
    void testEnterOnDifficultyOption() throws IOException {
        when(mockMenu.isSelected(0)).thenReturn(false);
        when(mockMenu.isSelected(1)).thenReturn(false);
        when(mockMenu.isSelected(2)).thenReturn(true);
        when(mockMenu.isSelected(3)).thenReturn(false);
        when(mockMenu.isSelected(4)).thenReturn(false);

        KeyStroke enterKey = new KeyStroke(KeyType.Enter);

        menuController.step(mockGame, enterKey, 16L);

        verify(mockMenu).cycleDifficulty();
        verify(mockGame, never()).setState(any());
    }

    @Test
    void testEnterOnCreditsOption() throws IOException {
        when(mockMenu.isSelected(0)).thenReturn(false);
        when(mockMenu.isSelected(1)).thenReturn(false);
        when(mockMenu.isSelected(2)).thenReturn(false);
        when(mockMenu.isSelected(3)).thenReturn(true);
        when(mockMenu.isSelected(4)).thenReturn(false);

        KeyStroke enterKey = new KeyStroke(KeyType.Enter);

        menuController.step(mockGame, enterKey, 16L);

        verify(mockGame).setState(any(CreditsState.class));
    }

    @Test
    void testEnterOnExitOption() throws IOException {
        when(mockMenu.isSelected(0)).thenReturn(false);
        when(mockMenu.isSelected(1)).thenReturn(false);
        when(mockMenu.isSelected(2)).thenReturn(false);
        when(mockMenu.isSelected(3)).thenReturn(false);
        when(mockMenu.isSelected(4)).thenReturn(true);

        KeyStroke enterKey = new KeyStroke(KeyType.Enter);

        menuController.step(mockGame, enterKey, 16L);

        verify(mockGame).setState(null);
    }

    @Test
    void testEnterOnPlayWithNormalDifficulty() throws IOException {
        when(mockMenu.isSelected(0)).thenReturn(true);
        when(mockMenu.isSelected(1)).thenReturn(false);
        when(mockMenu.isSelected(2)).thenReturn(false);
        when(mockMenu.isSelected(3)).thenReturn(false);
        when(mockMenu.isSelected(4)).thenReturn(false);
        when(mockMenu.getSelectedDifficulty()).thenReturn(Difficulty.NORMAL);

        KeyStroke enterKey = new KeyStroke(KeyType.Enter);

        menuController.step(mockGame, enterKey, 16L);

        verify(mockGame).setState(any(GameState.class));
    }

    @Test
    void testEnterOnPlayWithHardDifficulty() throws IOException {
        when(mockMenu.isSelected(0)).thenReturn(true);
        when(mockMenu.isSelected(1)).thenReturn(false);
        when(mockMenu.isSelected(2)).thenReturn(false);
        when(mockMenu.isSelected(3)).thenReturn(false);
        when(mockMenu.isSelected(4)).thenReturn(false);
        when(mockMenu.getSelectedDifficulty()).thenReturn(Difficulty.HARD);

        KeyStroke enterKey = new KeyStroke(KeyType.Enter);

        menuController.step(mockGame, enterKey, 16L);

        verify(mockGame).setState(any(GameState.class));
    }

    @Test
    void testStepWithCharacterKey() throws IOException {
        KeyStroke charKey = new KeyStroke('a', false, false);

        menuController.step(mockGame, charKey, 16L);

        verify(mockMenu, never()).nextEntry();
        verify(mockMenu, never()).previousEntry();
        verify(mockGame, never()).setState(any());
    }

    @Test
    void testStepWithMultipleDifferentKeys() throws IOException {
        when(mockMenu.isSelected(2)).thenReturn(true);

        menuController.step(mockGame, new KeyStroke(KeyType.ArrowUp), 16L);
        menuController.step(mockGame, new KeyStroke(KeyType.ArrowDown), 16L);
        menuController.step(mockGame, new KeyStroke(KeyType.Enter), 16L);

        verify(mockMenu).previousEntry();
        verify(mockMenu).nextEntry();
        verify(mockMenu).cycleDifficulty();
    }
}
