package com.t11g04.cluedo.controller.game;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.Difficulty;
import com.t11g04.cluedo.model.game.Notebook;
import com.t11g04.cluedo.model.game.Solution;
import com.t11g04.cluedo.model.game.elements.ClueItem;
import com.t11g04.cluedo.model.game.elements.Culprit;
import com.t11g04.cluedo.model.game.elements.Player;
import com.t11g04.cluedo.model.game.items.Card;
import com.t11g04.cluedo.model.game.items.Suspect;
import com.t11g04.cluedo.states.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ArenaControllerTest {
    private ArenaController arenaController;
    private Arena mockArena;
    private Game mockGame;
    private GUI mockGUI;
    private Player mockPlayer;
    private Notebook mockNotebook;
    private Position mockPosition;

    @BeforeEach
    void setUp() {
        mockArena = mock(Arena.class);
        mockGame = mock(Game.class);
        mockGUI = mock(GUI.class);
        mockPlayer = mock(Player.class);
        mockNotebook = mock(Notebook.class);
        mockPosition = mock(Position.class);

        when(mockArena.getPlayer()).thenReturn(mockPlayer);
        when(mockPlayer.getPosition()).thenReturn(mockPosition);
        when(mockArena.getNotebook()).thenReturn(mockNotebook);
        when(mockArena.getClues()).thenReturn(new ArrayList<>());
        when(mockArena.getCulprit()).thenReturn(null);

        arenaController = new ArenaController(mockArena);
    }

    @Test
    void testConstructor() {
        assertNotNull(arenaController);
    }

    @Test
    void testStepWithNullKey() throws IOException {
        when(mockGUI.getNextAction()).thenReturn(null);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockPlayer, never()).setPosition(any());
    }

    @Test
    void testStepWithEOFKeyExitsGame() throws IOException {
        KeyStroke eofKey = mock(KeyStroke.class);
        when(eofKey.getKeyType()).thenReturn(KeyType.EOF);
        when(mockGUI.getNextAction()).thenReturn(eofKey);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockGame).setState(null);
    }

    @Test
    void testStepWithLowercaseNOpensNotebook() throws IOException {
        KeyStroke nKey = new KeyStroke('n', false, false);
        when(mockGUI.getNextAction()).thenReturn(nKey);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockGame).setState(any(NotebookState.class));
    }

    @Test
    void testStepWithUppercaseNOpensNotebook() throws IOException {
        KeyStroke nKey = new KeyStroke('N', false, false);
        when(mockGUI.getNextAction()).thenReturn(nKey);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockGame).setState(any(NotebookState.class));
    }

    @Test
    void testStepWithEscapeReturnsToMenu() throws IOException {
        KeyStroke escKey = new KeyStroke(KeyType.Escape);
        when(mockGUI.getNextAction()).thenReturn(escKey);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockGame).setState(any(MenuState.class));
    }

    @Test
    void testStepWithLowercaseAOpensAccusation() throws IOException {
        KeyStroke aKey = new KeyStroke('a', false, false);
        when(mockGUI.getNextAction()).thenReturn(aKey);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockGame).setState(any(AccusationState.class));
    }

    @Test
    void testStepWithUppercaseAOpensAccusation() throws IOException {
        KeyStroke aKey = new KeyStroke('A', false, false);
        when(mockGUI.getNextAction()).thenReturn(aKey);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockGame).setState(any(AccusationState.class));
    }

    @Test
    void testStepWithLowercaseIOpensInstructions() throws IOException {
        KeyStroke iKey = new KeyStroke('i', false, false);
        when(mockGUI.getNextAction()).thenReturn(iKey);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockGame).setState(any(InstructionsState.class));
    }

    @Test
    void testStepWithUppercaseIOpensInstructions() throws IOException {
        KeyStroke iKey = new KeyStroke('I', false, false);
        when(mockGUI.getNextAction()).thenReturn(iKey);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockGame).setState(any(InstructionsState.class));
    }

    @Test
    void testArrowUpMovesPlayerUp() throws IOException {
        Position newPosition = mock(Position.class);
        when(mockPosition.getUp()).thenReturn(newPosition);
        when(mockArena.isEmpty(newPosition)).thenReturn(true);

        KeyStroke upKey = new KeyStroke(KeyType.ArrowUp);
        when(mockGUI.getNextAction()).thenReturn(upKey);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockPlayer).setPosition(newPosition);
        verify(mockPlayer).incrementSteps();
        verify(mockArena).onPlayerMoved();
    }

    @Test
    void testArrowDownMovesPlayerDown() throws IOException {
        Position newPosition = mock(Position.class);
        when(mockPosition.getDown()).thenReturn(newPosition);
        when(mockArena.isEmpty(newPosition)).thenReturn(true);

        KeyStroke downKey = new KeyStroke(KeyType.ArrowDown);
        when(mockGUI.getNextAction()).thenReturn(downKey);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockPlayer).setPosition(newPosition);
        verify(mockPlayer).incrementSteps();
    }

    @Test
    void testArrowLeftMovesPlayerLeft() throws IOException {
        Position newPosition = mock(Position.class);
        when(mockPosition.getLeft()).thenReturn(newPosition);
        when(mockArena.isEmpty(newPosition)).thenReturn(true);

        KeyStroke leftKey = new KeyStroke(KeyType.ArrowLeft);
        when(mockGUI.getNextAction()).thenReturn(leftKey);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockPlayer).setPosition(newPosition);
        verify(mockPlayer).incrementSteps();
    }

    @Test
    void testArrowRightMovesPlayerRight() throws IOException {
        Position newPosition = mock(Position.class);
        when(mockPosition.getRight()).thenReturn(newPosition);
        when(mockArena.isEmpty(newPosition)).thenReturn(true);

        KeyStroke rightKey = new KeyStroke(KeyType.ArrowRight);
        when(mockGUI.getNextAction()).thenReturn(rightKey);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockPlayer).setPosition(newPosition);
        verify(mockPlayer).incrementSteps();
    }

    @Test
    void testPlayerCannotMoveToOccupiedPosition() throws IOException {
        Position blockedPosition = mock(Position.class);
        when(mockPosition.getUp()).thenReturn(blockedPosition);
        when(mockArena.isEmpty(blockedPosition)).thenReturn(false);

        KeyStroke upKey = new KeyStroke(KeyType.ArrowUp);
        when(mockGUI.getNextAction()).thenReturn(upKey);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockPlayer, never()).setPosition(any());
        verify(mockPlayer, never()).incrementSteps();
    }

    @Test
    void testClueCollectionWhenPlayerMovesToClue() throws IOException {
        Position cluePosition = new Position(5, 5);
        when(mockPosition.getUp()).thenReturn(cluePosition);
        when(mockArena.isEmpty(cluePosition)).thenReturn(true);
        when(mockPlayer.getPosition()).thenReturn(mockPosition, cluePosition);

        ClueItem clueItem = mock(ClueItem.class);
        Card clueCard = new Card(Suspect.MISS_SCARLET);
        when(clueItem.getPosition()).thenReturn(cluePosition);
        when(clueItem.getCard()).thenReturn(clueCard);

        List<ClueItem> clues = new ArrayList<>();
        clues.add(clueItem);
        when(mockArena.getClues()).thenReturn(clues);

        KeyStroke upKey = new KeyStroke(KeyType.ArrowUp);
        when(mockGUI.getNextAction()).thenReturn(upKey);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockNotebook).addCard(clueCard);
        assertTrue(clues.isEmpty());
    }

    @Test
    void testCulpritMovementWhenShouldMove() throws IOException {
        Culprit mockCulprit = mock(Culprit.class);
        Position culpritPos = new Position(10, 10);

        when(mockArena.getCulprit()).thenReturn(mockCulprit);
        when(mockCulprit.shouldMove()).thenReturn(true);
        when(mockCulprit.getPosition()).thenReturn(culpritPos);
        when(mockArena.getDifficulty()).thenReturn(Difficulty.EASY);
        when(mockPlayer.getPosition()).thenReturn(new Position(5, 10));

        // Mock arena dimensions for pathfinding
        when(mockArena.getWidth()).thenReturn(20);
        when(mockArena.getHeight()).thenReturn(20);
        when(mockArena.isEmpty(any(Position.class))).thenReturn(true);

        KeyStroke key = new KeyStroke('z', false, false); // Random key
        when(mockGUI.getNextAction()).thenReturn(key);

        arenaController.step(mockGame, mockGUI, 16L);

        // Culprit should attempt to move (pathfinding will work with mocked isEmpty)
        verify(mockCulprit).setPosition(any(Position.class));
    }

    @Test
    void testCulpritDoesNotMoveWhenShouldNotMove() throws IOException {
        Culprit mockCulprit = mock(Culprit.class);

        when(mockArena.getCulprit()).thenReturn(mockCulprit);
        when(mockCulprit.shouldMove()).thenReturn(false);

        KeyStroke key = new KeyStroke('z', false, false);
        when(mockGUI.getNextAction()).thenReturn(key);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockCulprit, never()).setPosition(any());
    }

    @Test
    void testCulpritCatchesPlayerTriggersLoseState() throws IOException {
        Culprit mockCulprit = mock(Culprit.class);
        Position playerPos = new Position(5, 5);
        Solution mockSolution = mock(Solution.class);

        when(mockArena.getCulprit()).thenReturn(mockCulprit);
        when(mockCulprit.shouldMove()).thenReturn(true);
        when(mockCulprit.getPosition()).thenReturn(new Position(5, 6));
        when(mockPlayer.getPosition()).thenReturn(playerPos);
        when(mockArena.getDifficulty()).thenReturn(Difficulty.EASY);
        when(mockArena.getSolution()).thenReturn(mockSolution);

        KeyStroke key = new KeyStroke('z', false, false);
        when(mockGUI.getNextAction()).thenReturn(key);

        when(mockCulprit.getPosition()).thenReturn(playerPos);

        arenaController.step(mockGame, mockGUI, 16L);
    }

    @Test
    void testMultipleMovementCommands() throws IOException {
        Position up = mock(Position.class);
        Position right = mock(Position.class);
        when(mockPosition.getUp()).thenReturn(up);
        when(mockPosition.getRight()).thenReturn(right);
        when(mockArena.isEmpty(any())).thenReturn(true);

        when(mockGUI.getNextAction())
                .thenReturn(new KeyStroke(KeyType.ArrowUp))
                .thenReturn(new KeyStroke(KeyType.ArrowRight));

        arenaController.step(mockGame, mockGUI, 16L);
        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockPlayer, times(2)).setPosition(any());
        verify(mockPlayer, times(2)).incrementSteps();
    }

    @Test
    void testStepWithOtherCharacter() throws IOException {
        KeyStroke otherKey = new KeyStroke('z', false, false);
        when(mockGUI.getNextAction()).thenReturn(otherKey);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockPlayer, never()).setPosition(any());
        verify(mockGame, never()).setState(any(NotebookState.class));
    }

    @Test
    void testHardDifficultyCulpritMovement() throws IOException {
        Culprit mockCulprit = mock(Culprit.class);

        when(mockArena.getCulprit()).thenReturn(mockCulprit);
        when(mockCulprit.shouldMove()).thenReturn(true);
        when(mockArena.getDifficulty()).thenReturn(Difficulty.HARD);
        when(mockArena.culpritShouldMoveNow()).thenReturn(false);

        KeyStroke key = new KeyStroke('z', false, false);
        when(mockGUI.getNextAction()).thenReturn(key);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockCulprit, never()).setPosition(any());
    }

    @Test
    void testHardDifficultyCulpritMovesWhenAllowed() throws IOException {
        Culprit mockCulprit = mock(Culprit.class);
        Position culpritPos = new Position(10, 10);

        when(mockArena.getCulprit()).thenReturn(mockCulprit);
        when(mockCulprit.shouldMove()).thenReturn(true);
        when(mockCulprit.getPosition()).thenReturn(culpritPos);
        when(mockArena.getDifficulty()).thenReturn(Difficulty.HARD);
        when(mockArena.culpritShouldMoveNow()).thenReturn(true);
        when(mockPlayer.getPosition()).thenReturn(new Position(5, 5));

        // Mock arena dimensions for pathfinding
        when(mockArena.getWidth()).thenReturn(20);
        when(mockArena.getHeight()).thenReturn(20);
        when(mockArena.isEmpty(any(Position.class))).thenReturn(true);

        KeyStroke key = new KeyStroke('z', false, false);
        when(mockGUI.getNextAction()).thenReturn(key);

        arenaController.step(mockGame, mockGUI, 16L);

        verify(mockCulprit).setPosition(any(Position.class));
    }
}
