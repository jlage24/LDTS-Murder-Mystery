package com.t11g04.cluedo.viewer.menu;

import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Notebook;
import com.t11g04.cluedo.model.game.items.Card;
import com.t11g04.cluedo.model.game.items.Room;
import com.t11g04.cluedo.model.game.items.Suspect;
import com.t11g04.cluedo.model.game.items.Weapon;

public class NotebookViewer {
    private final Notebook model;

    public NotebookViewer(Notebook model) {
        this.model = model;
    }

    public void draw(GUI gui) {
        gui.clear();

        gui.drawText(5, 2, "DETECTIVE NOTEBOOK", "#FFFFFF");
        gui.drawText(5, 3, "Press 'N' or 'ESC' to return", "#AAAAAA");

        int col1 = 5, col2 = 30, col3 = 55;
        int y = 6;

        // Draw Headers
        gui.drawText(col1, y, "SUSPECTS", "#FFFF00");
        gui.drawText(col2, y, "WEAPONS", "#FFFF00");
        gui.drawText(col3, y, "ROOMS", "#FFFF00");
        y += 2;

        // Draw Lists
        int startY = y;

        // SUSPECTS
        y = startY;
        for (Suspect s: Suspect.values()) {
            drawEntry(gui, col1, y,  s.name(), new Card(s));
            y++;
        }

        // WEAPONS
        y = startY;
        for (Weapon w: Weapon.values()) {
            drawEntry(gui, col2, y, w.name(), new Card(w));
            y++;
        }

        // ROOMS
        y = startY;
        for (Room r : Room.values()) {
            drawEntry(gui, col3, y, r.name(), new Card(r));
            y++;
        }
    }

    private void drawEntry(GUI gui, int x, int y, String name, Card card) {
        boolean seen = model.hasSeen(card);

        if (seen) {
            // If the card is found, draw it green with an [X]
            gui.drawText(x, y, "[X] " + name, "#00FF00");
        } else {
            // Otherwise, draw it white with an [ ]
            gui.drawText(x, y, "[ ] " + name, "#FFFFFF");
        }
    }
}
