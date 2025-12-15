package com.t11g04.cluedo.viewer.menu;

import com.t11g04.cluedo.gui.GUI;

public class CreditsViewer {
    private static final int TERM_WIDTH = 100;
    private static final int TERM_HEIGHT = 50;

    public void draw(GUI gui) {
        int boxWidth = 60;
        int boxHeight = 28;
        int boxX = (TERM_WIDTH - boxWidth) / 2;
        int boxY = (TERM_HEIGHT - boxHeight) / 2;
        drawBorder(gui, boxX, boxY, boxWidth, boxHeight);

        // Title
        int titleX = boxX + 20;
        gui.drawText(titleX, boxY + 2, "╔════════════════╗", "#FFD700");
        gui.drawText(titleX, boxY + 3, "║     CREDITS    ║", "#FFD700");
        gui.drawText(titleX, boxY + 4, "╚════════════════╝", "#FFD700");
        int y = boxY + 7;
        int centerX = boxX + 15;

        // Game title
        gui.drawText(centerX + 7, y, "MURDER MYSTERY", "#FFD700");
        y++;
        gui.drawText(centerX + 3, y, "A Cluedo Inspired Game", "#AAAAAA");
        y += 3;

        // Team
        gui.drawText(boxX + 5, y, "DEVELOPED BY:", "#FFFFFF");
        y += 2;
        gui.drawText(boxX + 10, y, "Diogo Afonso", "#00FF00");
        y++;
        gui.drawText(boxX + 10, y, "up202406470@up.pt", "#888888");
        y += 2;
        gui.drawText(boxX + 10, y, "Joao Lage", "#00FF00");
        y++;
        gui.drawText(boxX + 10, y, "up202406458@up.pt", "#888888");
        y += 2;
        gui.drawText(boxX + 10, y, "Joao Maia", "#00FF00");
        y++;
        gui.drawText(boxX + 10, y, "up202406371@up.pt", "#888888");
        y += 3;

        // Course
        gui.drawText(boxX + 5, y, "LDTS 2025/26 - Group T11G04", "#AAAAAA");
        y++;
        gui.drawText(boxX + 5, y, "FEUP", "#888888");

        // Bottom
        gui.drawText(boxX + 14, boxY + boxHeight - 3, "Press ENTER or ESC to return", "#888888");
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
