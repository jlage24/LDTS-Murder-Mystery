package com.t11g04.cluedo.viewer.game;

import com.googlecode.lanterna.input.KeyStroke;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.elements.Player;
import com.t11g04.cluedo.model.game.elements.Wall;
import java.io.IOException;
import java.util.List;

public class ArenaViewer {
    public void draw(GUI gui, Arena arena){
        gui.clear();
        List<Wall> walls = arena.getWalls();
        // Draw each wall as "#" character in brown
        for (Wall wall : walls){
            gui.drawText(wall.getPosition().getX(), wall.getPosition().getY(), "#", "#A52A2A");
        }
        // Draw player
        Player player = arena.getPlayer();
        gui.drawText(player.getPosition().getX(), player.getPosition().getY(), "D", "#FF0000");

    }
}
