package com.t11g04.cluedo.model.game;

import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.elements.ClueItem;
import com.t11g04.cluedo.model.game.items.Card;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Distributor {
    public static void scatterClues(Arena arena) {
        List<Card> cluesToHide = arena.getScatteredClues();
        if (cluesToHide == null) return;

        List<ClueItem> physicalItems = new ArrayList<>();
        Random random = new Random();

        int width = arena.getWidth();
        int height = arena.getHeight();

        for (Card card : cluesToHide) {
            Position pos;
            int tries = 0;
            do {
                pos = new Position(random.nextInt(width), random.nextInt(height));
                tries++;
            } while (!isSafe(arena, pos, physicalItems) && tries < 100);

            if (tries < 100) {
                physicalItems.add(new ClueItem(pos.getX(), pos.getY(), card));
            }
        }
        arena.setClues(physicalItems);
    }

    private static boolean isSafe(Arena arena, Position pos, List<ClueItem> existingItems) {
        if (!arena.isEmpty(pos)) return false;
        if (arena.getPlayer() != null && arena.getPlayer().getPosition().equals(pos)) return false;
        for (ClueItem item : existingItems) {
            if (item.getPosition().equals(pos)) return false;
        }
        if (!isEmptySpace(arena, pos)) return false;
        return true;
    }

    private static boolean isEmptySpace(Arena arena, Position pos) {
        List<String> mapLines = arena.getMapLines();

        if (mapLines == null) return true;
        int x = pos.getX();
        int y = pos.getY();
        if (y < 0 || y >= mapLines.size()) return false;
        String line = mapLines.get(y);
        if (x < 0 || x >= line.length()) return false;
        char c = line.charAt(x);
        return c == ' ';
    }
}
