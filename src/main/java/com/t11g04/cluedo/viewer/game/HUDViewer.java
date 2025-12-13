package com.t11g04.cluedo.viewer.game;

import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Arena;

public class HUDViewer {
    public void draw(GUI gui, Arena arena) {
        int cluesCollected = arena.getNotebook().getSeenCards().size();
        int totalClues = arena.getScatteredClues().size() + 3;
        int steps = arena.getPlayer().getStepsTaken();

        drawBackground(gui);
        gui.drawText(2, 1, "Steps: " + steps, "#FFFFFF");
        if(cluesCollected == totalClues){
            gui.drawText(20, 1, "Clues: " + cluesCollected + "/" + totalClues, "#00FF00");
        } else{
            gui.drawText(20, 1, "Clues: " + cluesCollected + "/" + totalClues, "#FFFFFF");
        }
        gui.drawText(40, 1, "Press 'N' for Notebook", "#AAAAAA");
        gui.drawText(65, 1, "Press 'A' to Accuse", "#AAAAAA");
    }

    private void drawBackground(GUI gui) {
        for (int x = 0; x < 100; x++) {
            gui.drawText(x, 0, " ", "#000000");
        }
    }
}
