package com.t11g04.cluedo.model.menu;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Menu {
    private List<String> options = new ArrayList<>(); // list of options
    private int currentOption; // current option selected

    public Menu() throws IOException {
        options.add("Start");
        options.add("Exit");
        this.currentOption = 0;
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
}
