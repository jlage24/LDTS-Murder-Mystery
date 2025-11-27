package com.t11g04.cluedo.viewer.menu;

import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.menu.Menu;

public class MenuViewer {
    private final Menu model;

    public MenuViewer(Menu model) {
        this.model = model;
    }

    public void draw(GUI gui) {
        // Draw title at the top
        gui.drawText(5, 5, "MYSTERY MURDER", "#FFFFFF");

        // Draw options below the title (starts at y = 7)
        for (int i = 0; i < model.getNumberEntries(); i++) {
            gui.drawText(5, 7 + i, model.getEntry(i), model.isSelected(i) ? "#FFD700" : "#FFFFFF");
        }
    }
}
