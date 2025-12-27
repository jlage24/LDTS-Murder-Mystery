package com.t11g04.cluedo.viewer.menu;

import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.items.Room;
import com.t11g04.cluedo.model.game.items.Suspect;
import com.t11g04.cluedo.model.game.items.Weapon;
import com.t11g04.cluedo.model.menu.Accusation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AccusationViewerTest {
    private AccusationViewer accusationViewer;
    private Accusation mockAccusation;
    private GUI mockGUI;

    @BeforeEach
    void setUp() {
        mockAccusation = mock(Accusation.class);
        mockGUI = mock(GUI.class);

        when(mockAccusation.getSelectedSuspect()).thenReturn(Suspect.MISS_SCARLET);
        when(mockAccusation.getSelectedWeapon()).thenReturn(Weapon.CANDLESTICK);
        when(mockAccusation.getSelectedRoom()).thenReturn(Room.LIBRARY);

        accusationViewer = new AccusationViewer(mockAccusation);
    }

    @Test
    void testConstructor() {
        assertNotNull(accusationViewer);
    }

    @Test
    void testDrawWithActiveRow0() throws IOException {
        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), anyString(), anyString());

        verify(mockAccusation, times(2)).getSelectedSuspect();
        verify(mockAccusation, times(2)).getSelectedWeapon();
        verify(mockAccusation, times(2)).getSelectedRoom();
    }

    @Test
    void testDrawWithActiveRow1() throws IOException {
        accusationViewer.draw(mockGUI, 1);

        verify(mockAccusation, times(2)).getSelectedSuspect();
        verify(mockAccusation, times(2)).getSelectedWeapon();
        verify(mockAccusation, times(2)).getSelectedRoom();
    }

    @Test
    void testDrawWithActiveRow2() throws IOException {
        accusationViewer.draw(mockGUI, 2);

        verify(mockAccusation, times(2)).getSelectedSuspect();
        verify(mockAccusation, times(2)).getSelectedWeapon();
        verify(mockAccusation, times(2)).getSelectedRoom();
    }

    @Test
    void testDrawBorder() throws IOException {
        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("╔"), anyString());
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("╗"), anyString());
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("╚"), anyString());
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("╝"), anyString());
    }

    @Test
    void testDrawTitle() throws IOException {
        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("MAKE YOUR ACCUSATION"), eq("#FF0000"));
    }

    @Test
    void testDrawAccusationPreview() throws IOException {
        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Your accusation"), anyString());
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Miss Scarlet"), anyString());
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Candlestick"), anyString());
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Library"), anyString());
    }

    @Test
    void testDrawCombinationLocks() throws IOException {
        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("WHO?"), anyString());
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("WITH WHAT?"), anyString());
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("WHERE?"), anyString());
    }

    @Test
    void testActiveRow0Highlighted() throws IOException {
        accusationViewer.draw(mockGUI, 0);

        // Only the active lock (row 0) shows arrows, so just 1 up and 1 down arrow
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), eq("▲"), eq("#FFD700"));
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), eq("▼"), eq("#FFD700"));
    }

    @Test
    void testActiveRow1Highlighted() throws IOException {
        accusationViewer.draw(mockGUI, 1);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), eq("▲"), eq("#FFD700"));
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), eq("▼"), eq("#FFD700"));
    }

    @Test
    void testActiveRow2Highlighted() throws IOException {
        accusationViewer.draw(mockGUI, 2);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), eq("▲"), eq("#FFD700"));
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), eq("▼"), eq("#FFD700"));
    }

    @Test
    void testInactiveRowsNotHighlighted() throws IOException {
        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), anyString(), eq("#AAAAAA"));
    }

    @Test
    void testDrawInstructions() throws IOException {
        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Change selection"), anyString());
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Change category"), anyString());
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Submit accusation"), anyString());
    }

    @Test
    void testFormatSuspectName() throws IOException {
        when(mockAccusation.getSelectedSuspect()).thenReturn(Suspect.MISS_SCARLET);

        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Miss Scarlet"), anyString());
    }

    @Test
    void testFormatWeaponName() throws IOException {
        when(mockAccusation.getSelectedWeapon()).thenReturn(Weapon.CANDLESTICK);

        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Candlestick"), anyString());
    }

    @Test
    void testFormatRoomName() throws IOException {
        when(mockAccusation.getSelectedRoom()).thenReturn(Room.LIBRARY);

        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Library"), anyString());
    }

    @Test
    void testDifferentSuspects() throws IOException {
        when(mockAccusation.getSelectedSuspect()).thenReturn(Suspect.COLONEL_MUSTARD);

        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Colonel Mustard"), anyString());
    }

    @Test
    void testDifferentWeapons() throws IOException {
        when(mockAccusation.getSelectedWeapon()).thenReturn(Weapon.WRENCH);

        accusationViewer.draw(mockGUI, 1);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Wrench"), anyString());
    }

    @Test
    void testDifferentRooms() throws IOException {
        when(mockAccusation.getSelectedRoom()).thenReturn(Room.BALLROOM);

        accusationViewer.draw(mockGUI, 2);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Ballroom"), anyString());
    }

    @Test
    void testLockBorderDrawing() throws IOException {
        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeast(3)).drawText(anyInt(), anyInt(), contains("┌"), anyString());
        verify(mockGUI, atLeast(3)).drawText(anyInt(), anyInt(), contains("┐"), anyString());
        verify(mockGUI, atLeast(3)).drawText(anyInt(), anyInt(), contains("└"), anyString());
        verify(mockGUI, atLeast(3)).drawText(anyInt(), anyInt(), contains("┘"), anyString());
    }

    @Test
    void testActiveLockBorderColor() throws IOException {
        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("┌"), eq("#FFD700"));
    }

    @Test
    void testInactiveLockBorderColor() throws IOException {
        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("┌"), eq("#666666"));
    }

    @Test
    void testSeparatorDrawing() throws IOException {
        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeast(2)).drawText(anyInt(), anyInt(), contains("═"), eq("#555555"));
    }

    @Test
    void testMultipleDrawCalls() throws IOException {
        accusationViewer.draw(mockGUI, 0);
        accusationViewer.draw(mockGUI, 1);
        accusationViewer.draw(mockGUI, 2);

        verify(mockAccusation, times(6)).getSelectedSuspect();
        verify(mockAccusation, times(6)).getSelectedWeapon();
        verify(mockAccusation, times(6)).getSelectedRoom();
    }

    @Test
    void testCyclingThroughAllRows() throws IOException {
        for (int row = 0; row < 3; row++) {
            accusationViewer.draw(mockGUI, row);
        }

        verify(mockAccusation, times(6)).getSelectedSuspect();
        verify(mockAccusation, times(6)).getSelectedWeapon();
        verify(mockAccusation, times(6)).getSelectedRoom();
    }

    @Test
    void testLongNameTruncation() throws IOException {
        when(mockAccusation.getSelectedSuspect()).thenReturn(Suspect.PROFESSOR_PLUM);

        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Professor"), anyString());
    }

    @Test
    void testPreviewTextFormatting() throws IOException {
        when(mockAccusation.getSelectedSuspect()).thenReturn(Suspect.MISS_SCARLET);
        when(mockAccusation.getSelectedWeapon()).thenReturn(Weapon.CANDLESTICK);
        when(mockAccusation.getSelectedRoom()).thenReturn(Room.LIBRARY);

        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("with"), eq("#FFD700"));
        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("in"), eq("#FFD700"));
    }

    @Test
    void testAllSuspectsRenderable() throws IOException {
        for (Suspect s : Suspect.values()) {
            when(mockAccusation.getSelectedSuspect()).thenReturn(s);
            assertDoesNotThrow(() -> accusationViewer.draw(mockGUI, 0));
        }
    }

    @Test
    void testAllWeaponsRenderable() throws IOException {
        for (Weapon w : Weapon.values()) {
            when(mockAccusation.getSelectedWeapon()).thenReturn(w);
            assertDoesNotThrow(() -> accusationViewer.draw(mockGUI, 1));
        }
    }

    @Test
    void testAllRoomsRenderable() throws IOException {
        for (Room r : Room.values()) {
            when(mockAccusation.getSelectedRoom()).thenReturn(r);
            assertDoesNotThrow(() -> accusationViewer.draw(mockGUI, 2));
        }
    }

    @Test
    void testActiveRowIndicatorsPosition() throws IOException {
        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, times(1)).drawText(anyInt(), anyInt(), eq("▲"), eq("#FFD700"));
        verify(mockGUI, times(1)).drawText(anyInt(), anyInt(), eq("▼"), eq("#FFD700"));
    }

    @Test
    void testTitleBoxDrawing() throws IOException {
        accusationViewer.draw(mockGUI, 0);

        verify(mockGUI, atLeastOnce()).drawText(anyInt(), anyInt(), contains("═══════"), eq("#FF0000"));
    }
}
