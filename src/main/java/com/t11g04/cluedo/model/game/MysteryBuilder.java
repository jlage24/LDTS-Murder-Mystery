package com.t11g04.cluedo.model.game;

import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.items.*;
import com.t11g04.cluedo.model.game.elements.Culprit;
import com.t11g04.cluedo.model.game.elements.Player;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Arrays;
import java.util.Random;

public class MysteryBuilder {
    private void placeCulprit(Arena arena, Difficulty difficulty){
        Random random = new Random();
        Position pos;
        int tries = 0;

        do {
            int x = random.nextInt(arena.getWidth());
            int y = random.nextInt(arena.getHeight());
            pos = new Position(x, y);
            tries++;
        } while ((!arena.isEmpty(pos) || pos.equals(arena.getPlayer().getPosition())) && tries < 100);

        int moveCooldown = difficulty.getCulpritCooldown();
        arena.setCulprit(new Culprit(pos.getX(), pos.getY(), moveCooldown));
    }


    public static void configureArena(Arena arena, Difficulty difficulty){
        // Prepare decks
        List<Suspect> suspects = new ArrayList<>(Arrays.asList(Suspect.values()));
        List<Weapon> weapons = new ArrayList<>(Arrays.asList(Weapon.values()));
        List<Room> rooms = new ArrayList<>(Arrays.asList(Room.values()));

        Collections.shuffle(suspects);
        Collections.shuffle(weapons);
        Collections.shuffle(rooms);

        // Pick Solution (Index 0)
        Solution solution = new Solution(suspects.remove(0), weapons.remove(0), rooms.remove(0));
        arena.setSolution(solution);

        // Collect ALL remaining innocent cards
        List<Card> innocentCards = new ArrayList<>();
        for (Suspect s : suspects){
            innocentCards.add(new Card(s));
        }
        for (Weapon w : weapons){
            innocentCards.add(new Card(w));
        }
        for (Room r : rooms){
            innocentCards.add(new Card(r));
        }

        Collections.shuffle(innocentCards);

        // Create Notebook and Deal Starting Hand (e.g., 3 cards)
        Notebook notebook = new Notebook();
        int handSize = 3;
        for (int i = 0; i < handSize; i++) {
            if (!innocentCards.isEmpty()) {
                notebook.addCard(innocentCards.remove(0));
            }
        }
        arena.setNotebook(notebook);

        // Store the REST as Scattered Clues (to be placed on map later)
        arena.setScatteredClues(innocentCards);

        new MysteryBuilder().placeCulprit(arena, difficulty);
    }

    // Default for tests
    public static void configureArena(Arena arena){
        configureArena(arena, Difficulty.NORMAL);
    }
}
