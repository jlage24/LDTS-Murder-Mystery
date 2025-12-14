package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Solution;
import com.t11g04.cluedo.model.menu.Menu;

import java.io.IOException;

public class LoseState extends State<Solution> {
    private static final int TERM_WIDTH = 100;
    private static final int TERM_HEIGHT = 50;

    public LoseState(Solution solution) {
        super(solution);
    }

    @Override
    public void step(Game game, GUI gui, long time) throws IOException {
        Solution solution = getModel();

        int boxWidth = 60;
        int boxHeight = 30;
        int boxX = (TERM_WIDTH - boxWidth) / 2;
        int boxY = (TERM_HEIGHT - boxHeight) / 2;

        drawBorder(gui, boxX, boxY, boxWidth, boxHeight);

        drawLoseArt(gui, boxX + 7, boxY + 3);

        int msgY = boxY + 9;
        gui.drawText(boxX + 21, msgY, "Wrong Accusation!", "#FF0000");
        gui.drawText(boxX + 15, msgY + 2, "The real culprit got away...", "#AAAAAA");

        gui.drawText(boxX + 2, msgY + 4, repeat("═", boxWidth - 4), "#555555");

        gui.drawText(boxX + 23, msgY + 6, "THE TRUTH WAS:", "#FFD700");

        drawSolutionBox(gui, boxX + 6, msgY + 8, solution);

        gui.drawText(boxX + 2, boxY + 24, repeat("═", boxWidth - 4), "#555555");

        gui.drawText(boxX + 15, boxY + 26, "Press ENTER to return to menu", "#888888");
        gui.drawText(boxX + 21, boxY + 27, "Press ESC to exit", "#888888");

        KeyStroke key = gui.getNextAction();
        if (handleWindowClose(game, key)) return;

        if (key != null) {
            if (key.getKeyType() == KeyType.Enter) {
                game.setState(new MenuState(new Menu()));
            } else if (key.getKeyType() == KeyType.Escape) {
                game.setState(null);
            }
        }
    }

    private void drawLoseArt(GUI gui, int boxX, int startY) {
        String[] art = {
                " ╔═╗╔═╗╔═╗╔═╗  ╔═╗╦  ╔═╗╔═╗╔═╗╔╦╗",
                " ║  ╠═╣╚═╗║╣   ║  ║  ║ ║╚═╗║╣  ║║",
                " ╚═╝╩ ╩╚═╝╚═╝  ╚═╝╩═╝╚═╝╚═╝╚═╝═╩╝"
        };

        int artX = boxX + 6;
        for (int i = 0; i < art.length; i++) {
            gui.drawText(artX, startY + i, art[i], "#FF0000");
        }
    }

    private void drawSolutionBox(GUI gui, int x, int y, Solution solution) {
        int width = 48;

        gui.drawText(x, y, "╔" + repeat("═", width - 2) + "╗", "#FFD700");
        gui.drawText(x, y + 1, "║" + repeat(" ", width - 2) + "║", "#FFD700");
        gui.drawText(x, y + 2, "║" + repeat(" ", width - 2) + "║", "#FFD700");
        gui.drawText(x, y + 3, "║" + repeat(" ", width - 2) + "║", "#FFD700");
        gui.drawText(x, y + 4, "║" + repeat(" ", width - 2) + "║", "#FFD700");
        gui.drawText(x, y + 5, "║" + repeat(" ", width - 2) + "║", "#FFD700");
        gui.drawText(x, y + 6, "╚" + repeat("═", width - 2) + "╝", "#FFD700");

        String suspect = formatName(solution.getMurderer().name());
        String weapon = formatName(solution.getWeapon().name());
        String room = formatName(solution.getScene().name());

        gui.drawText(x + 4, y + 2, "WHO:   " + suspect, "#FFFFFF");
        gui.drawText(x + 4, y + 3, "WITH:  " + weapon, "#FFFFFF");
        gui.drawText(x + 4, y + 4, "WHERE: " + room, "#FFFFFF");
    }

    private void drawBorder(GUI gui, int x, int y, int width, int height) {
        gui.drawText(x, y, "╔" + repeat("═", width - 2) + "╗", "#FF0000");

        for (int i = 1; i < height - 1; i++) {
            gui.drawText(x, y + i, "║", "#FF0000");
            gui.drawText(x + width - 1, y + i, "║", "#FF0000");
        }

        gui.drawText(x, y + height - 1, "╚" + repeat("═", width - 2) + "╝", "#FF0000");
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
