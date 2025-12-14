package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.menu.Menu;

import java.io.IOException;

public class WinState extends State<Object> {
    private static final int TERM_WIDTH = 100;
    private static final int TERM_HEIGHT = 50;

    public WinState() {
        super(null);
    }

    @Override
    public void step(Game game, GUI gui, long time) throws IOException {
        int boxWidth = 60;
        int boxHeight = 30;
        int boxX = (TERM_WIDTH - boxWidth) / 2;
        int boxY = (TERM_HEIGHT - boxHeight) / 2;

        drawBorder(gui, boxX, boxY, boxWidth, boxHeight);

        drawWinArt(gui, boxX, boxY + 4);

        int msgY = boxY + 15;
        gui.drawText(boxX + 15, msgY, "Congratulations, Detective!", "#FFFFFF");
        gui.drawText(boxX + 11, msgY + 2, "You successfully solved the case!", "#00FF00");
        gui.drawText(boxX + 9, msgY + 4, "The culprit has been brought to justice.", "#AAAAAA");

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

    private void drawWinArt(GUI gui, int boxX, int startY) {
        String[] art = {
                "╦ ╦╔═╗╦ ╦  ╦ ╦ ╦ ╦═╗ ╦",
                "╚╦╝║ ║║ ║  ║║║ ║ ║ ║ ║",
                " ╩ ╚═╝╚═╝  ╚╩╝ ╩ ╩ ╩ o"
        };

        int artWidth = 25;
        int artX = boxX + (60 - artWidth) / 2;

        for (int i = 0; i < art.length; i++) {
            gui.drawText(artX, startY + i, art[i], "#00FF00");
        }

        gui.drawText(boxX + 9, startY + 5, "W ══════════════════════════════════ W", "#FFD700");
    }

    private void drawBorder(GUI gui, int x, int y, int width, int height) {
        gui.drawText(x, y, "╔" + repeat("═", width - 2) + "╗", "#00FF00");

        for (int i = 1; i < height - 1; i++) {
            gui.drawText(x, y + i, "║", "#00FF00");
            gui.drawText(x + width - 1, y + i, "║", "#00FF00");
        }

        gui.drawText(x, y + height - 1, "╚" + repeat("═", width - 2) + "╝", "#00FF00");
    }

    private String repeat(String str, int times) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < times; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
}
