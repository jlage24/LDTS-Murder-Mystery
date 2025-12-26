package com.t11g04.cluedo.viewer.menu;

import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Notebook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

public class NotebookViewerTest {
    private NotebookViewer viewer;
    private Notebook notebook;
    private GUI gui;

    @BeforeEach
    void setUp() {
        notebook = new Notebook();
        viewer = new NotebookViewer(notebook);
        gui = Mockito.mock(GUI.class);
    }

    @Test
    void testDrawNotebook() {
        viewer.draw(gui);
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), anyString(), anyString());
    }

    @Test
    void testDrawWithCards() {
        viewer.draw(gui);
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), anyString(), anyString());
    }

    @Test
    void testDrawPlayerHand() {
        viewer.draw(gui);
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), anyString(), anyString());
    }
}
