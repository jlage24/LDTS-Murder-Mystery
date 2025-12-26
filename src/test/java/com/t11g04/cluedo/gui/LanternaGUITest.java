package com.t11g04.cluedo.gui;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LanternaGUITest {
    private LanternaGUI gui;

    @BeforeEach
    void setUp() throws Exception {
        gui = new LanternaGUI(80, 40);
    }

    @Test
    void testInitialization() {
        assertNotNull(gui);
    }

    @Test
    void testDrawText() {
        assertDoesNotThrow(() -> gui.drawText(10, 10, "TEST", "#FFFFFF"));
    }

    @Test
    void testClear() {
        assertDoesNotThrow(() -> gui.clear());
    }

    @Test
    void testRefresh() {
        assertDoesNotThrow(() -> gui.refresh());
    }
}
