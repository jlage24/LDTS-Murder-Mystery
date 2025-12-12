package com.t11g04.cluedo.viewer.game;

import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.elements.ClueItem;
import com.t11g04.cluedo.model.game.elements.Player;
import com.t11g04.cluedo.model.game.elements.Wall;
import java.util.List;

public class ArenaViewer {
    private static final int HUD_HEIGHT = 2;

    public void draw(GUI gui, Arena arena){
        drawMap(gui, arena);
        drawPlayer(gui, arena.getPlayer());
        drawClues(gui, arena.getClues());
    }

    private void drawMap(GUI gui, Arena arena) {
        List<String> mapLines = arena.getMapLines();

        if (mapLines == null) return;

        for (int y = 0; y < mapLines.size(); y++) {
            String line = mapLines.get(y);
            for (int x = 0; x < line.length(); x++) {
                char c = line.charAt(x);
                if (c == '█') {
                    // Wall
                    gui.drawText(x, y + HUD_HEIGHT, "█", "#8B4513");
                } else if (c != ' ') {
                    // Text
                    gui.drawText(x, y + HUD_HEIGHT, String.valueOf(c), "#00FFFF");
                }
            }
        }
    }

    private void drawPlayer(GUI gui, Player player) {
        gui.drawText(
                player.getPosition().getX(),
                player.getPosition().getY() + HUD_HEIGHT,
                "D",
                "#FF0000"
        );
    }

    private void drawClues(GUI gui, List<ClueItem> clues) {
        for (ClueItem item : clues){
            gui.drawText(
                    item.getPosition().getX(),
                    item.getPosition().getY() + HUD_HEIGHT,
                    "?",
                    "#FFFF00"
            );
        }
    }
}
