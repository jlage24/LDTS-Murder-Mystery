package com.t11g04.cluedo.viewer.game;

import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.Notebook;
import com.t11g04.cluedo.model.game.elements.Player;
import com.t11g04.cluedo.model.game.items.Card;
import com.t11g04.cluedo.model.game.items.Suspect;
import com.t11g04.cluedo.model.game.items.Weapon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.*;

public class HUDViewerTest {
    private HUDViewer viewer;
    private Arena arena;
    private GUI gui;
    private Player player;
    private Notebook notebook;

    @BeforeEach
    void setUp() {
        arena = Mockito.mock(Arena.class);
        player = Mockito.mock(Player.class);
        notebook = Mockito.mock(Notebook.class);
        viewer = new HUDViewer();
        gui = Mockito.mock(GUI.class);

        when(arena.getPlayer()).thenReturn(player);
        when(arena.getNotebook()).thenReturn(notebook);
        when(arena.getScatteredClues()).thenReturn(new ArrayList<>());
        when(player.getStepsTaken()).thenReturn(0);
        when(player.getPosition()).thenReturn(new Position(10, 10));
        when(notebook.getSeenCards()).thenReturn(new ArrayList<>());
    }

    @Test
    void testDrawHUD() {
        viewer.draw(gui, arena, 0);
        verify(gui, atLeast(20)).drawText(anyInt(), anyInt(), anyString(), anyString());
    }

    @Test
    void testDrawStepCounter() {
        when(player.getStepsTaken()).thenReturn(42);
        viewer.draw(gui, arena, 0);
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Steps: 42"), anyString());
    }

    @Test
    void testDrawClueCounter() {
        List<Card> seenCards = new ArrayList<>();
        seenCards.add(new Card(Suspect.MISS_SCARLET));
        seenCards.add(new Card(Weapon.DAGGER));
        when(notebook.getSeenCards()).thenReturn(seenCards);
        viewer.draw(gui, arena, 0);
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Clues: 2"), anyString());
    }

    @Test
    void testDrawControls() {
        viewer.draw(gui, arena, 0);
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), eq("[N]"), eq("#00FFFF"));
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), eq("[A]"), eq("#00FFFF"));
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), eq("[I]"), eq("#00FFFF"));
    }

    @Test
    void testDrawWithNoCulprit() {
        when(arena.getCulprit()).thenReturn(null);
        assertDoesNotThrow(() -> viewer.draw(gui, arena, 0));
    }

    @Test
    void testDrawBorders() {
        viewer.draw(gui, arena, 0);
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), eq("╔"), eq("#FFD700"));
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), eq("╗"), eq("#FFD700"));
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), eq("╚"), eq("#FFD700"));
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), eq("╝"), eq("#FFD700"));
    }

    @Test
    void testProgressBarDrawn() {
        viewer.draw(gui, arena, 0);
        verify(gui, atLeastOnce()).drawText(anyInt(), eq(1), contains("["), anyString());
    }

    @Test
    void testDrawTitle() {
        viewer.draw(gui, arena, 0);
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), contains("MURDER MYSTERY"), eq("#FFD700"));
    }
}
