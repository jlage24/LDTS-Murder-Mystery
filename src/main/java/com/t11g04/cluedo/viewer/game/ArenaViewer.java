package com.t11g04.cluedo.viewer.game;

import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.elements.ClueItem;
import com.t11g04.cluedo.model.game.elements.Player;
import com.t11g04.cluedo.model.game.elements.Wall;

import java.io.IOException;
import java.util.List;
import com.t11g04.cluedo.model.game.elements.Culprit;


public class ArenaViewer {
<<<<<<< HEAD
    private static final int HUD_HEIGHT = 2;
=======
    private static final int HUD_HEIGHT = 2;
    private static final String DETECTIVE_SPRITE = "sprites/detective.png";
    private static final String CULPRIT_SPRITE = "sprites/culprit.png";

    private boolean useSprites = true;
>>>>>>> main

    public void draw(GUI gui, Arena arena){
        drawMap(gui, arena);
        drawClues(gui, arena.getClues());
        if (arena.getCulprit() != null){
            drawCulprit(gui, arena.getCulprit());
        }
        drawPlayer(gui, arena.getPlayer());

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
        Position pos = new Position(
                player.getPosition().getX(),
                player.getPosition().getY() + HUD_HEIGHT
        );

        if (useSprites) {
            try {
                SpriteRenderer.drawSprite(gui.getTextGraphics(), pos, DETECTIVE_SPRITE);
                return;
            } catch (IOException e) {
                System.err.println("Warning: Could not load detective sprite, using fallback");
                useSprites = false;
            }
        }

        gui.drawText(pos.getX(), pos.getY(), "D", "#FFD700");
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

    private void drawCulprit(GUI gui, Culprit culprit) {
        Position pos = new Position(
                culprit.getPosition().getX(),
                culprit.getPosition().getY() + HUD_HEIGHT
        );

        if (useSprites) {
            try {
                SpriteRenderer.drawSprite(gui.getTextGraphics(), pos, CULPRIT_SPRITE);
                return;
            } catch (IOException e) {
                // Silence fallback for culprit
            }
        }
        gui.drawText(culprit.getPosition().getX(), culprit.getPosition().getY() + HUD_HEIGHT, "C", "#FF0000");
    }
}
