package com.t11g04.cluedo.model.menu;

import com.t11g04.cluedo.model.game.Difficulty;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Menu {
    private List<String> options = new ArrayList<>(); // list of options
    private int currentOption; // current option selected
    private Difficulty selectedDifficulty = Difficulty.NORMAL;

    public Menu() throws IOException {
        options.add("Start");
        options.add("Instructions");
        options.add("Difficulty: Normal");
        options.add("Credits");
        options.add("Exit");
        this.currentOption = 0;
    }

    public Difficulty getSelectedDifficulty() {
        return selectedDifficulty;
    }

    public void cycleDifficulty() {
        selectedDifficulty = selectedDifficulty.next();
        options.set(2, "Difficulty: " + selectedDifficulty.getDisplayName());
    }

    public void nextEntry() {
        this.currentOption++;

        // If the option is out of bounds, reset to 0
        if (this.currentOption >= options.size()) {
            this.currentOption = 0;
        }
    }

    public void previousEntry() {
        this.currentOption--;

        // If the option is out of bounds, reset to the last option
        if (this.currentOption < 0) {
            this.currentOption = options.size() - 1;
        }
    }

    public String getEntry(int i) {
        return options.get(i); // get the option at index i
    }

    public boolean isSelected(int i) {
        return i == currentOption; // check if the option at index i is selected
    }

    public int getNumberEntries() {
        return options.size(); // get the number of options
    }

    public int getCurrentOption() {
        return currentOption;
    }
}
