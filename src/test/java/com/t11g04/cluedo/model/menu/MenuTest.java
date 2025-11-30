package com.t11g04.cluedo.model.menu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class MenuTest {
    private Menu menu;

    @BeforeEach
    void setUp() throws IOException {
        menu = new Menu();
    }

    @Test
    void initialSelectionIsFirst() {
        assertTrue(menu.isSelected(0));
    }

    @Test
    void nextEntryChangesSelection() {
        menu.nextEntry();

        assertFalse(menu.isSelected(0));
        assertTrue(menu.isSelected(1));
    }

    @Test
    void previousEntryChangesSelection() {
        menu.nextEntry(); // Go to index 1
        menu.previousEntry(); // Back to index 0

        assertTrue(menu.isSelected(0));
    }

    @Test
    void hasMultipleEntries() {
        assertTrue(menu.getNumberEntries() > 0);
    }

    @Test
    void getEntryReturnsString() {
        assertNotNull(menu.getEntry(0));
    }
}