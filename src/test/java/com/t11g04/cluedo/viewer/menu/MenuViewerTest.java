package com.t11g04.cluedo.viewer.menu;

import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.menu.Menu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import static org.mockito.Mockito.*;

class MenuViewerTest {
    private MenuViewer viewer;
    private Menu menu;
    private GUI gui;

    @BeforeEach
    void setUp() throws IOException {
        menu = new Menu();
        viewer = new MenuViewer(menu);
        gui = Mockito.mock(GUI.class);
    }

    @Test
    void testDrawMenuTitle() throws IOException {
        viewer.draw(gui);
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), anyString(), anyString());
    }

    @Test
    void testDrawMenuOptions() throws IOException {
        viewer.draw(gui);
        verify(gui, atLeast(5)).drawText(anyInt(), anyInt(), anyString(), anyString());
    }

    @Test
    void testDrawSelectedOption() throws IOException {
        viewer.draw(gui);
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Start"), anyString());
    }

    @Test
    void testDrawDifficultyOption() throws IOException {
        viewer.draw(gui);
        verify(gui, atLeastOnce()).drawText(anyInt(), anyInt(), contains("Difficulty"), anyString());
    }

    @Test
    void testDrawAfterNavigation() throws IOException {
        menu.nextEntry();
        viewer.draw(gui);
        verify(gui, atLeast(5)).drawText(anyInt(), anyInt(), anyString(), anyString());
    }
}
