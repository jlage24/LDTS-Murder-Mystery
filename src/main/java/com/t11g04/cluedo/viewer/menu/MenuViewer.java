package com.t11g04.cluedo.viewer.menu;

import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.menu.Menu;

public class MenuViewer {
    private final Menu model;
    private static final int TERM_WIDTH = 100;
    private static final int TERM_HEIGHT = 50;

    public MenuViewer(Menu model) {
        this.model = model;
    }

    public void draw(GUI gui) {
        // Calculate center position for the box
        int boxWidth = 50;
        int boxHeight = 34;
        int boxX = (TERM_WIDTH - boxWidth) / 2;  // = 25
        int boxY = (TERM_HEIGHT - boxHeight) / 2; // = 9

        // Draw main border
        drawBorder(gui, boxX, boxY, boxWidth, boxHeight);

        // Draw ASCII art title (centered inside box)
        drawTitle(gui, boxX, boxY + 3);

        // Draw subtitle
        int subtitleX = boxX + (boxWidth - 28) / 2;
        gui.drawText(subtitleX, boxY + 10, "A Cluedo Inspired Game", "#888888");

        // Draw separator
        gui.drawText(boxX + 2, boxY + 12, repeat("─", boxWidth - 4), "#555555");

        // Draw menu options (centered)
        drawMenuOptions(gui, boxX, boxY + 14);

        // Draw separator
        gui.drawText(boxX + 2, boxY + 24, repeat("─", boxWidth - 4), "#555555");
        drawInstructions(gui, boxX + 8, boxY + 26);
        if (model.isSelected(2)) {
            drawDifficultyHint(gui, boxX + 2, boxY + 30);
        }
    }

    private void drawBorder(GUI gui, int x, int y, int width, int height) {
        // Top border
        gui.drawText(x, y, "╔" + repeat("═", width - 2) + "╗", "#666666");

        // Side borders
        for (int i = 1; i < height - 1; i++) {
            gui.drawText(x, y + i, "║", "#666666");
            gui.drawText(x + width - 1, y + i, "║", "#666666");
        }

        // Bottom border
        gui.drawText(x, y + height - 1, "╚" + repeat("═", width - 2) + "╝", "#666666");
    }

    private void drawTitle(GUI gui, int boxX, int startY) {
        // ASCII Art for "MURDER MYSTERY"
        String[] titleArt = {
                "╔╦╗╦ ╦╦═╗╔╦╗╔═╗╦═╗",
                "║║║║ ║╠╦╝ ║║║╣ ╠╦╝",
                "╩ ╩╚═╝╩╚══╩╝╚═╝╩╚═",
                "╔╦╗╦ ╦╔═╗╔╦╗╔═╗╦═╗╦ ╦",
                "║║║╚╦╝╚═╗ ║ ║╣ ╠╦╝╚╦╝",
                "╩ ╩ ╩ ╚═╝ ╩ ╚═╝╩╚═ ╩ "
        };
        int titleWidth = 26;
        int titleX = boxX + (50 - titleWidth) / 2;
        for (int i = 0; i < titleArt.length; i++) {
            gui.drawText(titleX, startY + i, titleArt[i], "#FF0000");
        }
    }

    private void drawMenuOptions(GUI gui, int boxX, int startY) {
        int spacing = 2;
        for (int i = 0; i < model.getNumberEntries(); i++) {
            int currentY = startY + (i * spacing);
            String option = model.getEntry(i);
            int optionX = boxX + 12;
            if (model.isSelected(i)) {
                gui.drawText(optionX, currentY, "┃ ► " + option, "#FFD700");
            } else {
                gui.drawText(optionX + 4, currentY, option, "#AAAAAA");
            }
        }
    }

    private void drawInstructions(GUI gui, int x, int y) {
        gui.drawText(x, y, "↑↓  Navigate Options", "#888888");
        gui.drawText(x, y + 1, "⏎   Confirm Selection", "#888888");
    }

    private void drawDifficultyHint(GUI gui, int x, int y) {
        String hint = getDifficultyDescription();
        int width = 46;
        gui.drawText(x, y, "╔" + repeat("═", width - 2) + "╗", "#00FF00");
        gui.drawText(x, y + 1, "║ " + centerText(hint, width - 4) + " ║", "#00FF00");
        gui.drawText(x, y + 2, "║ " + centerText("Press ENTER to cycle difficulty", width - 4) + " ║", "#00FF00");
        gui.drawText(x, y + 3, "╚" + repeat("═", width - 2) + "╝", "#00FF00");
    }

    private String getDifficultyDescription() {
        switch (model.getSelectedDifficulty().toString().toUpperCase()) {
            case "EASY":
                return "Boring, but still playable";
            case "NORMAL":
                return "Balanced challenge for detectives";
            case "HARD":
                return "Probably impossible, but feel free to try!";
            default:
                return "Choose your challenge level";
        }
    }

    private String centerText(String text, int width) {
        if (text.length() >= width) {
            return text.substring(0, width);
        }
        int totalPadding = width - text.length();
        int leftPadding = totalPadding / 2;
        int rightPadding = totalPadding - leftPadding;
        return repeat(" ", leftPadding) + text + repeat(" ", rightPadding);
    }

    private String repeat(String str, int times) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < times; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
}
