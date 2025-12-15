package com.t11g04.cluedo.viewer.game;

import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.Arena;

public class HUDViewer {
    private static final int HUD_WIDTH = 100;

    public void draw(GUI gui, Arena arena, long frameCount) {
        int cluesCollected = arena.getNotebook().getSeenCards().size();
        int totalClues = arena.getScatteredClues().size() + 3;
        int steps = arena.getPlayer().getStepsTaken();

        drawTopBorder(gui);
        drawMainHUD(gui, steps, cluesCollected, totalClues);
        drawBottomBorder(gui);
        drawCulpritWarning(gui, arena, frameCount);
    }

    private void drawTopBorder(GUI gui) {
        gui.drawText(0, 0, "╔", "#FFD700");
        gui.drawText(1, 0, "═══", "#FFD700");
        gui.drawText(4, 0, " [!]MURDER MYSTERY ", "#FFD700");
        gui.drawText(23, 0, "═══", "#FFD700");
        for (int x = 26; x < HUD_WIDTH - 1; x++) {
            gui.drawText(x, 0, "═", "#FFD700");
        }
        gui.drawText(HUD_WIDTH - 1, 0, "╗", "#FFD700");
    }

    private void drawMainHUD(GUI gui, int steps, int cluesCollected, int totalClues) {
        gui.drawText(0, 1, "║", "#FFD700");

        // Steps
        String stepsText = String.format("Steps: %d", steps);
        gui.drawText(2, 1, stepsText, getStepsColor(steps));

        gui.drawText(18, 1, "│", "#666666");

        // Clues
        String cluesText = String.format("Clues: %d/%d", cluesCollected, totalClues);
        String cluesColor = (cluesCollected == totalClues) ? "#00FF00" : "#FFFFFF";
        gui.drawText(20, 1, cluesText, cluesColor);

        // Progress Bar for clues
        String progressBar = createProgressBar(cluesCollected, totalClues, 10);
        gui.drawText(35, 1, progressBar, cluesColor);

        gui.drawText(48, 1, "│", "#666666");

        // Controls
        gui.drawText(50, 1, "[N]", "#00FFFF");
        gui.drawText(53, 1, "otebook", "#AAAAAA");

        gui.drawText(63, 1, "[A]", "#00FFFF");
        gui.drawText(66, 1, "ccuse", "#AAAAAA");

        gui.drawText(74, 1, "[I]", "#00FFFF");
        gui.drawText(77, 1, "nfo", "#AAAAAA");

        for (int x = 82; x < HUD_WIDTH - 1; x++) {
            gui.drawText(x, 1, " ", "#000000");
        }

        gui.drawText(HUD_WIDTH - 1, 1, "║", "#FFD700");
    }

    private void drawCulpritWarning(GUI gui, Arena arena, long frame) {
        if (arena.getCulprit() == null) return;
        int distance = calculateDistance(
                arena.getPlayer().getPosition(),
                arena.getCulprit().getPosition()
        );
        String message;
        String color;
        if (distance <= 3) {
            message = "⚠ ⚠ CULPRIT NEARBY! ⚠ ⚠";
            color = (frame / 20) % 2 == 0 ? "#FF0000" : "#FFFFFF";
        } else if (distance <= 6) {
            message = "⚠ Footsteps nearby...";
            color = "#FF8800";
        } else if (distance <= 10) {
            message = "Something feels off...";
            color = "#FFD700";
        } else {
            return;
        }
        int x = (HUD_WIDTH - message.length()) / 2;
        gui.drawText(x, 3, message, color);
    }

    private int calculateDistance(Position p1, Position p2) {
        return Math.abs(p1.getX() - p2.getX()) + Math.abs(p1.getY() - p2.getY());
    }

    private void drawBottomBorder(GUI gui) {
        gui.drawText(0, 2, "╚", "#FFD700");
        for (int x = 1; x < HUD_WIDTH - 1; x++) {
            gui.drawText(x, 2, "═", "#FFD700");
        }
        gui.drawText(HUD_WIDTH - 1, 2, "╝", "#FFD700");
    }

    private String createProgressBar(int current, int total, int barLength) {
        int filled = (int) Math.round((double) current / total * barLength);
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < barLength; i++) {
            if (i < filled) {
                bar.append("█");
            } else {
                bar.append("░");
            }
        }
        bar.append("]");
        return bar.toString();
    }

    private String getStepsColor(int steps) {
        // In case we want to add a step limit, it's prepared for that
        return "#FFFFFF";
    }
}
