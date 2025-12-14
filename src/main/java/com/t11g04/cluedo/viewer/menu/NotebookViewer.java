package com.t11g04.cluedo.viewer.menu;

import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Notebook;
import com.t11g04.cluedo.model.game.items.Card;
import com.t11g04.cluedo.model.game.items.Room;
import com.t11g04.cluedo.model.game.items.Suspect;
import com.t11g04.cluedo.model.game.items.Weapon;

public class NotebookViewer {
    private final Notebook model;

    private static final int TERM_WIDTH = 100;
    private static final int TERM_HEIGHT = 50;

    public NotebookViewer(Notebook model) {
        this.model = model;
    }

    public void draw(GUI gui) {
        int boxWidth = 90;
        int boxHeight = 40;
        int boxX = (TERM_WIDTH - boxWidth) / 2;  // Centered
        int boxY = (TERM_HEIGHT - boxHeight) / 2;

        drawBorder(gui, boxX, boxY, boxWidth, boxHeight);

        drawTitle(gui, boxX, boxY + 2);

        drawProgress(gui, boxX, boxY + 5);

        gui.drawText(boxX + 2, boxY + 7, repeat("═", boxWidth - 4), "#555555");

        drawHeaders(gui, boxX);

        drawColumns(gui, boxX);

        gui.drawText(boxX + 2, boxY + boxHeight - 4, repeat("═", boxWidth - 4), "#555555");

        drawInstructions(gui, boxX, boxY + boxHeight - 3);
    }

    private void drawBorder(GUI gui, int x, int y, int width, int height) {

        gui.drawText(x, y, "╔" + repeat("═", width - 2) + "╗", "#666666");

        for (int i = 1; i < height - 1; i++) {
            gui.drawText(x, y + i, "║", "#666666");
            gui.drawText(x + width - 1, y + i, "║", "#666666");
        }

        gui.drawText(x, y + height - 1, "╚" + repeat("═", width - 2) + "╝", "#666666");
    }

    private void drawTitle(GUI gui, int boxX, int titleY) {
        int titleX = boxX + 28;
        gui.drawText(titleX, titleY, "╔══════════════════════════════╗", "#FFD700");
        gui.drawText(titleX, titleY + 1, "║     DETECTIVE'S NOTEBOOK     ║", "#FFD700");
        gui.drawText(titleX, titleY + 2, "╚══════════════════════════════╝", "#FFD700");
    }

    private void drawProgress(GUI gui, int boxX, int y) {
        int totalClues = Suspect.values().length-1 + Weapon.values().length-1 + Room.values().length-1;
        int foundClues = model.getSeenCards().size();

        String progressText = String.format("Clues Found: %d / %d", foundClues, totalClues);
        int progressX = boxX + 33;

        gui.drawText(progressX + 2, y, progressText, "#FFFFFF");

        int barWidth = 30;
        int filled = (foundClues * barWidth) / totalClues;
        String bar = "[" + repeat("█", filled) + repeat("░", barWidth - filled) + "]";
        gui.drawText(progressX - 5, y + 1, bar, "#00FF00");
    }

    private void drawHeaders(GUI gui, int boxX) {
        int headerY = 15;
        int col1 = boxX + 8;
        int col2 = boxX + 35;
        int col3 = boxX + 62;

        gui.drawText(col1, headerY, "╔═════════════════╗", "#FFD700");
        gui.drawText(col1, headerY + 1, "║    SUSPECTS     ║", "#FFD700");
        gui.drawText(col1, headerY + 2, "╚═════════════════╝", "#FFD700");

        gui.drawText(col2, headerY, "╔═════════════════╗", "#FFD700");
        gui.drawText(col2, headerY + 1, "║     WEAPONS     ║", "#FFD700");
        gui.drawText(col2, headerY + 2, "╚═════════════════╝", "#FFD700");

        gui.drawText(col3, headerY, "╔═════════════════╗", "#FFD700");
        gui.drawText(col3, headerY + 1, "║      ROOMS      ║", "#FFD700");
        gui.drawText(col3, headerY + 2, "╚═════════════════╝", "#FFD700");
    }

    private void drawColumns(GUI gui, int boxX) {
        int startY = 19;
        int col1 = boxX + 10;
        int col2 = boxX + 37;
        int col3 = boxX + 64;

        int y = startY;
        for (Suspect s : Suspect.values()) {
            drawEntry(gui, col1, y, formatName(s.name()), new Card(s));
            y++;
        }

        y = startY;
        for (Weapon w : Weapon.values()) {
            drawEntry(gui, col2, y, formatName(w.name()), new Card(w));
            y++;
        }

        y = startY;
        for (Room r : Room.values()) {
            drawEntry(gui, col3, y, formatName(r.name()), new Card(r));
            y++;
        }
    }

    private void drawEntry(GUI gui, int x, int y, String name, Card card) {
        boolean seen = model.hasSeen(card);

        if (seen) {
            gui.drawText(x, y, "✓ " + name, "#00FF00");
        } else {
            gui.drawText(x, y, "□ " + name, "#666666");
        }
    }

    private void drawInstructions(GUI gui, int boxX, int y) {
        int instrX = boxX + 30;
        gui.drawText(instrX, y, "Press N or ESC to return to game", "#888888");
    }

    private String formatName(String name) {
        String[] parts = name.split("_");
        StringBuilder formatted = new StringBuilder();

        for (String part : parts) {
            if (formatted.length() > 0) formatted.append(" ");
            formatted.append(part.charAt(0))
                    .append(part.substring(1).toLowerCase());
        }

        return formatted.toString();
    }

    private String repeat(String str, int times) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < times; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
}
