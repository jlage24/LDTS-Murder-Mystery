package com.t11g04.cluedo.viewer.game;

import com.googlecode.lanterna.input.KeyStroke;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.game.elements.Wall;
import java.io.IOException;

public class ArenaViewer {
    public void draw(GUI gui, Arena arena){
        gui.clear();
        for (Wall wall : arena.getWalls()){
            gui.drawText(wall.getPosition().getX(), wall.getPosition().getY(), "#", "#A52A2A");
        }
        try{
            gui.refresh();
        } catch (IOException e){
            e.printStackTrace();
        }
    }
}
