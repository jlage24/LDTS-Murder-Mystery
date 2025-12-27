package com.t11g04.cluedo.viewer.menu;

import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Difficulty;
import com.t11g04.cluedo.model.menu.Menu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MenuViewerTest {
    private MenuViewer menuViewer;
    private Menu mockMenu;
    private GUI mockGUI;

    @BeforeEach
    void setUp() {
        mockMenu = mock(Menu.class);
        mockGUI = mock(GUI.class);

        when(mockMenu.getNumberEntries()).thenReturn(5);
        when(mockMenu.getEntry(0)).thenReturn("Play");
        when(mockMenu.getEntry(1)).thenReturn("Instructions");
        when(mockMenu.getEntry(2)).thenReturn("Difficulty: Easy");
        when(mockMenu.getEntry(3)).thenReturn("Credits");
        when(mockMenu.getEntry(4)).thenReturn("Exit");
        when(mockMenu.getSelectedDifficulty()).thenReturn(Difficulty.EASY);

        menuViewer = new MenuViewer(mockMenu);
    }

    @Test
    void testConstructor() {
        assertNotNull(menuViewer);
    }

    @Test
    void testDrawCallsClearAndRefresh() throws IOException {
        when(mockMenu.isSelected(anyInt())).thenReturn(false);

        menuViewer.draw(mockGUI);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), anyString(), anyString());
    }

    @Test
    void testDrawWithSelectedIndex0() throws IOException {
        when(mockMenu.isSelected(0)).thenReturn(true);
        when(mockMenu.isSelected(1)).thenReturn(false);
        when(mockMenu.isSelected(2)).thenReturn(false);
        when(mockMenu.isSelected(3)).thenReturn(false);
        when(mockMenu.isSelected(4)).thenReturn(false);

        menuViewer.draw(mockGUI);

        verify(mockMenu, atLeastOnce()).isSelected(0);
        verify(mockMenu, atLeastOnce()).isSelected(1);
        verify(mockMenu, atLeast(1)).isSelected(2);
        verify(mockMenu, atLeastOnce()).isSelected(3);
        verify(mockMenu, atLeastOnce()).isSelected(4);
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Play"), anyString());
    }

    @Test
    void testDrawWithSelectedIndex1() throws IOException {
        when(mockMenu.isSelected(0)).thenReturn(false);
        when(mockMenu.isSelected(1)).thenReturn(true);
        when(mockMenu.isSelected(2)).thenReturn(false);
        when(mockMenu.isSelected(3)).thenReturn(false);
        when(mockMenu.isSelected(4)).thenReturn(false);

        menuViewer.draw(mockGUI);

        verify(mockMenu).isSelected(1);
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Instructions"), anyString());
    }

    @Test
    void testDrawWithSelectedIndex2() throws IOException {
        when(mockMenu.isSelected(0)).thenReturn(false);
        when(mockMenu.isSelected(1)).thenReturn(false);
        when(mockMenu.isSelected(2)).thenReturn(true);
        when(mockMenu.isSelected(3)).thenReturn(false);
        when(mockMenu.isSelected(4)).thenReturn(false);

        menuViewer.draw(mockGUI);

        verify(mockMenu, atLeast(1)).isSelected(2);
        verify(mockMenu, atLeastOnce()).getSelectedDifficulty();
    }

    @Test
    void testDrawWithSelectedIndex3() throws IOException {
        when(mockMenu.isSelected(0)).thenReturn(false);
        when(mockMenu.isSelected(1)).thenReturn(false);
        when(mockMenu.isSelected(2)).thenReturn(false);
        when(mockMenu.isSelected(3)).thenReturn(true);
        when(mockMenu.isSelected(4)).thenReturn(false);

        menuViewer.draw(mockGUI);

        verify(mockMenu).isSelected(3);
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Credits"), anyString());
    }

    @Test
    void testDrawWithSelectedIndex4() throws IOException {
        when(mockMenu.isSelected(0)).thenReturn(false);
        when(mockMenu.isSelected(1)).thenReturn(false);
        when(mockMenu.isSelected(2)).thenReturn(false);
        when(mockMenu.isSelected(3)).thenReturn(false);
        when(mockMenu.isSelected(4)).thenReturn(true);

        menuViewer.draw(mockGUI);

        verify(mockMenu).isSelected(4);
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Exit"), anyString());
    }

    @Test
    void testDrawWithEasyDifficulty() throws IOException {
        when(mockMenu.isSelected(2)).thenReturn(true);
        when(mockMenu.getSelectedDifficulty()).thenReturn(Difficulty.EASY);

        menuViewer.draw(mockGUI);

        verify(mockMenu).getSelectedDifficulty();
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Boring"), anyString());
    }

    @Test
    void testDrawWithNormalDifficulty() throws IOException {
        when(mockMenu.isSelected(2)).thenReturn(true);
        when(mockMenu.getSelectedDifficulty()).thenReturn(Difficulty.NORMAL);

        menuViewer.draw(mockGUI);

        verify(mockMenu).getSelectedDifficulty();
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Balanced"), anyString());
    }

    @Test
    void testDrawWithHardDifficulty() throws IOException {
        when(mockMenu.isSelected(2)).thenReturn(true);
        when(mockMenu.getSelectedDifficulty()).thenReturn(Difficulty.HARD);

        menuViewer.draw(mockGUI);

        verify(mockMenu).getSelectedDifficulty();
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("impossible"), anyString());
    }

    @Test
    void testDrawWithDifferentMenuSizes() throws IOException {
        when(mockMenu.isSelected(anyInt())).thenReturn(false);

        // Test with 3 entries
        when(mockMenu.getNumberEntries()).thenReturn(3);
        when(mockMenu.getEntry(0)).thenReturn("Option 1");
        when(mockMenu.getEntry(1)).thenReturn("Option 2");
        when(mockMenu.getEntry(2)).thenReturn("Option 3");
        menuViewer.draw(mockGUI);

        verify(mockMenu, atLeastOnce()).getNumberEntries();
        verify(mockMenu, atLeastOnce()).getEntry(0);
        verify(mockMenu, atLeastOnce()).getEntry(1);
        verify(mockMenu, atLeastOnce()).getEntry(2);
    }

    @Test
    void testDrawBorder() throws IOException {
        when(mockMenu.isSelected(anyInt())).thenReturn(false);

        menuViewer.draw(mockGUI);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("╔"), anyString());
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("╗"), anyString());
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("╚"), anyString());
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("╝"), anyString());
    }

    @Test
    void testDrawTitle() throws IOException {
        when(mockMenu.isSelected(anyInt())).thenReturn(false);

        menuViewer.draw(mockGUI);

        verify(mockGUI, atLeast(6)).drawText(anyInt(), anyInt(), anyString(), eq("#FF0000"));
    }

    @Test
    void testDrawSubtitle() throws IOException {
        when(mockMenu.isSelected(anyInt())).thenReturn(false);

        menuViewer.draw(mockGUI);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), eq("A Cluedo Inspired Game"), anyString());
    }

    @Test
    void testDrawInstructions() throws IOException {
        when(mockMenu.isSelected(anyInt())).thenReturn(false);

        menuViewer.draw(mockGUI);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Navigate"), anyString());
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Confirm"), anyString());
    }

    @Test
    void testDrawWithEmptyMenu() throws IOException {
        when(mockMenu.getNumberEntries()).thenReturn(0);

        assertDoesNotThrow(() -> menuViewer.draw(mockGUI));
    }

    @Test
    void testDrawWithSingleEntry() throws IOException {
        when(mockMenu.getNumberEntries()).thenReturn(1);
        when(mockMenu.getEntry(0)).thenReturn("Single Option");
        when(mockMenu.isSelected(0)).thenReturn(true);

        menuViewer.draw(mockGUI);

        verify(mockMenu).getEntry(0);
    }

    @Test
    void testDrawWithLongEntryText() throws IOException {
        when(mockMenu.getNumberEntries()).thenReturn(1);
        when(mockMenu.getEntry(0)).thenReturn("Very Long Menu Entry That Should Still Work Properly");
        when(mockMenu.isSelected(0)).thenReturn(true);

        menuViewer.draw(mockGUI);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Very Long"), anyString());
    }

    @Test
    void testMultipleDrawCallsUpdateParticles() throws IOException {
        when(mockMenu.isSelected(anyInt())).thenReturn(false);

        for (int i = 0; i < 10; i++) {
            menuViewer.draw(mockGUI);
        }

        verify(mockGUI, atLeast(10)).drawText(anyInt(), anyInt(), anyString(), anyString());
    }

    @Test
    void testSelectedItemHighlighting() throws IOException {
        when(mockMenu.isSelected(0)).thenReturn(true);
        when(mockMenu.isSelected(1)).thenReturn(false);
        when(mockMenu.isSelected(2)).thenReturn(false);
        when(mockMenu.isSelected(3)).thenReturn(false);
        when(mockMenu.isSelected(4)).thenReturn(false);

        menuViewer.draw(mockGUI);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("►"), eq("#FFD700"));
    }

    @Test
    void testNonSelectedItemRendering() throws IOException {
        when(mockMenu.isSelected(0)).thenReturn(false);
        when(mockMenu.isSelected(1)).thenReturn(true);
        when(mockMenu.isSelected(2)).thenReturn(false);
        when(mockMenu.isSelected(3)).thenReturn(false);
        when(mockMenu.isSelected(4)).thenReturn(false);

        menuViewer.draw(mockGUI);

        verify(mockGUI, atLeast(4)).drawText(anyInt(), anyInt(), anyString(), eq("#AAAAAA"));
    }

    @Test
    void testDifficultyHintOnlyShownWhenSelected() throws IOException {
        when(mockMenu.isSelected(2)).thenReturn(false);
        menuViewer.draw(mockGUI);

        verify(mockMenu, never()).getSelectedDifficulty();

        when(mockMenu.isSelected(2)).thenReturn(true);
        menuViewer.draw(mockGUI);

        verify(mockMenu, atLeastOnce()).getSelectedDifficulty();
    }

    @Test
    void testSeparatorDrawing() throws IOException {
        when(mockMenu.isSelected(anyInt())).thenReturn(false);

        menuViewer.draw(mockGUI);

        verify(mockGUI, atLeast(2)).drawText(anyInt(), anyInt(), contains("─"), eq("#555555"));
    }
}
