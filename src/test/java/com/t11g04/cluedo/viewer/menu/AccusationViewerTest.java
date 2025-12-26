package com.t11g04.cluedo.viewer.menu;

import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.menu.Accusation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

public class AccusationViewerTest {
    private AccusationViewer viewer;
    private Accusation accusation;
    private GUI gui;

    @BeforeEach
    void setUp() {
        accusation = new Accusation();
        viewer = new AccusationViewer(accusation);
        gui = Mockito.mock(GUI.class);
    }

    @Test
    void testDrawAccusationScreen() {
        viewer.draw(gui, 0);
        verify(gui, atLeast(20)).drawText(anyInt(), anyInt(), anyString(), anyString());
    }

    @Test
    void testDrawWithDifferentActiveRow() {
        viewer.draw(gui, 1);
        verify(gui, atLeast(20)).drawText(anyInt(), anyInt(), anyString(), anyString());
    }

    @Test
    void testDrawAccusationPreview() {
        viewer.draw(gui, 0);
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), eq("Your accusation:"), eq("#AAAAAA"));
    }

    @Test
    void testDrawBorderAndTitle() {
        viewer.draw(gui, 0);
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), contains("MAKE YOUR ACCUSATION"), eq("#FF0000"));
    }

    @Test
    void testDrawInstructions() {
        viewer.draw(gui, 0);
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Change selection"), eq("#888888"));
    }
}
