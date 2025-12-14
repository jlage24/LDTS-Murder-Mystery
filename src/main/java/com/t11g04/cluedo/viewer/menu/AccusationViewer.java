package com.t11g04.cluedo.viewer.menu;

import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.menu.Accusation;

public class AccusationViewer {
    private final Accusation model;

    private static final int TERM_WIDTH = 100;
    private static final int TERM_HEIGHT = 50;

    public AccusationViewer(Accusation model) {
        this.model = model;
    }

    public void draw(GUI gui, int activeRow) {
        int boxWidth = 70;
        int boxHeight = 30;
        int boxX = (TERM_WIDTH - boxWidth) / 2;
        int boxY = (TERM_HEIGHT - boxHeight) / 2;

        drawBorder(gui, boxX, boxY, boxWidth, boxHeight);

        drawTitle(gui, boxX, boxY + 2);

        gui.drawText(boxX + 2, boxY + 6, repeat("═", boxWidth - 4), "#555555");

        drawAccusationPreview(gui, boxX, boxY + 8);

        drawCombinationLocks(gui, boxX, boxY + 12, activeRow);

        gui.drawText(boxX + 2, boxY + 23, repeat("═", boxWidth - 4), "#555555");

        drawInstructions(gui, boxX, boxY + 25);
    }

    private void drawBorder(GUI gui, int x, int y, int width, int height) {
        gui.drawText(x, y, "╔" + repeat("═", width - 2) + "╗", "#666666");

        for (int i = 1; i < height - 1; i++) {
            gui.drawText(x, y + i, "║", "#666666");
            gui.drawText(x + width - 1, y + i, "║", "#666666");
        }

        gui.drawText(x, y + height - 1, "╚" + repeat("═", width - 2) + "╝", "#666666");
    }

    private void drawTitle(GUI gui, int boxX, int y) {
        int titleX = boxX + 15;
        gui.drawText(titleX, y, "╔═══════════════════════════════════╗", "#FF0000");
        gui.drawText(titleX, y + 1, "║       MAKE YOUR ACCUSATION        ║", "#FF0000");
        gui.drawText(titleX, y + 2, "╚═══════════════════════════════════╝", "#FF0000");
    }

    private void drawAccusationPreview(GUI gui, int boxX, int y) {
        int centerX = boxX + 8;

        gui.drawText(centerX, y, "Your accusation:", "#AAAAAA");

        String accusation = formatName(model.getSelectedSuspect().name()) +
                " with " + formatName(model.getSelectedWeapon().name()) +
                " in " + formatName(model.getSelectedRoom().name());

        gui.drawText(centerX, y + 1, accusation, "#FFD700");
    }

    private void drawCombinationLocks(GUI gui, int boxX, int startY, int activeRow) {
        int col1 = boxX + 5;
        int col2 = boxX + 25;
        int col3 = boxX + 45;

        drawLock(gui, col1, startY, "WHO?",
                formatName(model.getSelectedSuspect().name()),
                activeRow == 0);

        drawLock(gui, col2, startY, "WITH WHAT?",
                formatName(model.getSelectedWeapon().name()),
                activeRow == 1);

        drawLock(gui, col3, startY, "WHERE?",
                formatName(model.getSelectedRoom().name()),
                activeRow == 2);
    }

    private void drawLock(GUI gui, int x, int y, String label, String value, boolean isActive) {
        String color = isActive ? "#FFD700" : "#AAAAAA";
        String borderColor = isActive ? "#FFD700" : "#666666";

        gui.drawText(x, y, "┌──────────────┐", borderColor);
        gui.drawText(x, y + 1, "│              │", borderColor);
        gui.drawText(x, y + 2, "│              │", borderColor);
        gui.drawText(x, y + 3, "│              │", borderColor);
        gui.drawText(x, y + 4, "│              │", borderColor);
        gui.drawText(x, y + 5, "│              │", borderColor);
        gui.drawText(x, y + 6, "└──────────────┘", borderColor);

        gui.drawText(x + 2, y + 1, centerInBox(label, 12), color);

        if (isActive) {
            gui.drawText(x + 7, y + 2, "▲", "#FFD700");
        }

        String displayValue = value.length() > 12 ? value.substring(0, 10) + ".." : value;
        gui.drawText(x + 2, y + 3, centerInBox(displayValue, 12), color);

        if (isActive) {
            gui.drawText(x + 7, y + 4, "▼", "#FFD700");
        }
    }

    private void drawInstructions(GUI gui, int boxX, int y) {
        int instrX = boxX + 8;
        gui.drawText(instrX, y, "↑↓  Change selection  |  ←→  Change category", "#888888");
        gui.drawText(instrX, y + 1, "⏎   Submit accusation  |  A/ESC  Return to game", "#888888");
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

    private String centerInBox(String text, int width) {
        if (text.length() >= width) return text.substring(0, width);
        int padding = (width - text.length()) / 2;
        return repeat(" ", padding) + text;
    }

    private String repeat(String str, int times) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < times; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
}
