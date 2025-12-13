package com.t11g04.cluedo.viewer.menu;

import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.menu.Accusation;

public class AccusationViewer {
    private final Accusation model;

    public AccusationViewer(Accusation model){
        this.model = model;
    }

    public void draw(GUI gui, int activeRow){
        gui.drawText(30, 5, "MAKE YOUR ACCUSATION", "#FFFFFF");
        gui.drawText(20, 7, "Use Arrow Keys to navigate, ENTER to submit", "#AAAAAA");

        int startY = 12;

        // Draw questions
        drawRow(gui, startY, "WHO?", model.getSelectedSuspect().name(), activeRow == 0);
        drawRow(gui, startY + 3, "WITH WHAT?", model.getSelectedWeapon().name(), activeRow == 1);
        drawRow(gui, startY + 6, "WHERE?", model.getSelectedRoom().name(), activeRow == 2);

        // Draw instructions
        gui.drawText(5, startY + 10, "↑↓ to change row  |  ←→ to change selection  |  ENTER to confirm | 'A' or ESC to return ", "#888888");
    }

    private void drawRow(GUI gui, int y, String label, String value, boolean isActive){
        String color = isActive ? "#FFD700" : "#FFFFFF";
        String arrow = isActive ? ">" : " ";

        gui.drawText(25, y, arrow + " " + label, color);
        gui.drawText(40, y, "[ " + value + " ]", color);

        if (isActive){
            gui.drawText(38, y, "◄", "#FFD700");
            gui.drawText(45 + value.length(), y, "►", "#FFD700");
        }
    }
}
