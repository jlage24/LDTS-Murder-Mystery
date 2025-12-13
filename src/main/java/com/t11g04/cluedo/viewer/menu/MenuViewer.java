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
        gui.drawText(38, 8, "MURDER MYSTERY", "#FFD700");
        gui.drawText(38, 9, "A Cluedo Game", "#AAAAAA");

        // Draw options below the title
        for (int i = 0; i < model.getNumberEntries(); i++) {
            String prefix = model.isSelected(i) ? "> " : "  ";
            String color = model.isSelected(i) ? "#FFD700" : "#FFFFFF";
            gui.drawText(40, 12 + i * 2, prefix + model.getEntry(i), color);
        }

        // Instructions
        gui.drawText(32, 20, "Use Arrow Keys to Navigate", "#888888");
        gui.drawText(32, 21, "Press ENTER to Select", "#888888");

        if (model.isSelected(1)) {
            gui.drawText(32, 23, "Press ENTER to cycle difficulty", "#00FF00");
        }
    }
}
