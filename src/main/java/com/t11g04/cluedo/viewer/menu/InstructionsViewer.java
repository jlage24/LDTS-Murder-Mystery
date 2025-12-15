package com.t11g04.cluedo.viewer.menu;

import com.t11g04.cluedo.gui.GUI;

public class InstructionsViewer {
    private static final int TERM_WIDTH = 100;
    private static final int TERM_HEIGHT = 50;

    public void draw(GUI gui) {
        int boxWidth = 70;
        int boxHeight = 36;
        int boxX = (TERM_WIDTH - boxWidth) / 2;
        int boxY = (TERM_HEIGHT - boxHeight) / 2;
        drawBorder(gui, boxX, boxY, boxWidth, boxHeight);

        // Title
        int titleX = boxX + 18;
        gui.drawText(titleX, boxY + 2, "╔═══════════════════════════╗", "#FFD700");
        gui.drawText(titleX, boxY + 3, "║        HOW TO PLAY        ║", "#FFD700");
        gui.drawText(titleX, boxY + 4, "╚═══════════════════════════╝", "#FFD700");
        int y = boxY + 7;
        int leftMargin = boxX + 5;

        // Objective
        gui.drawText(leftMargin, y, "OBJECTIVE:", "#FFD700");
        y++;
        gui.drawText(leftMargin, y, "Solve the murder mystery by finding clues around the mansion.", "#FFFFFF");
        y++;
        gui.drawText(leftMargin, y, "Identify the SUSPECT, WEAPON, and ROOM to win!", "#FFFFFF");
        y += 2;

        // Controls
        gui.drawText(leftMargin, y, "CONTROLS:", "#FFD700");
        y++;
        gui.drawText(leftMargin, y, "Arrow Keys     Move your detective", "#AAAAAA");
        y++;
        gui.drawText(leftMargin, y, "N              Open your Notebook", "#AAAAAA");
        y++;
        gui.drawText(leftMargin, y, "A              Make an Accusation", "#AAAAAA");
        y++;
        gui.drawText(leftMargin, y, "ESC            Return to Menu", "#AAAAAA");
        y += 2;

        // Gameplay
        gui.drawText(leftMargin, y, "GAMEPLAY:", "#FFD700");
        y++;
        gui.drawText(leftMargin, y, "- Walk around to collect clues (marked as ?)", "#FFFFFF");
        y++;
        gui.drawText(leftMargin, y, "- Each clue reveals info about the crime", "#FFFFFF");
        y++;
        gui.drawText(leftMargin, y, "- Check your notebook (N) to track progress", "#FFFFFF");
        y++;
        gui.drawText(leftMargin, y, "- Avoid the culprit hunting you!", "#FF0000");
        y++;
        gui.drawText(leftMargin, y, "- HARD: Potions appear every 30 steps if none is in", "#6A5BFF");
        y++;
        gui.drawText(leftMargin, y, "  the arena to slow down the culprit", "#6A5BFF");
        y++;
        gui.drawText(leftMargin, y, "- Make your accusation (A) when ready", "#FFFFFF");
        y += 2;

        // Win/Lose
        gui.drawText(leftMargin, y, "WIN/LOSE:", "#FFD700");
        y++;
        gui.drawText(leftMargin, y, "WIN   Correct accusation (all 3 elements)", "#00FF00");
        y++;
        gui.drawText(leftMargin, y, "LOSE  Wrong accusation or caught by culprit", "#FF0000");

        // Bottom
        gui.drawText(boxX + 17, boxY + boxHeight - 3, "Press ENTER or ESC to return", "#888888");
    }

    private void drawBorder(GUI gui, int x, int y, int width, int height) {
        gui.drawText(x, y, "╔" + repeat("═", width - 2) + "╗", "#666666");
        for (int i = 1; i < height - 1; i++) {
            gui.drawText(x, y + i, "║", "#666666");
            gui.drawText(x + width - 1, y + i, "║", "#666666");
        }
        gui.drawText(x, y + height - 1, "╚" + repeat("═", width - 2) + "╝", "#666666");
    }

    private String repeat(String str, int times) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < times; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
}
