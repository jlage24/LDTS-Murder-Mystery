package com.t11g04.cluedo;

import com.t11g04.cluedo.gui.LanternaGUI;
import com.t11g04.cluedo.model.menu.Menu;
import com.t11g04.cluedo.states.DummyState;
import com.t11g04.cluedo.states.MenuState;
import com.t11g04.cluedo.states.State;

import java.io.IOException;

public class Game {
    private final LanternaGUI gui;
    private State state;

    public Game() throws IOException {
        this.gui = new LanternaGUI(100, 50);
        this.state = new MenuState(new Menu());
    }

    public void run() throws IOException {
        int FPS = 60; // run slowly for now
        int frameTime = 1000 / FPS;

        while (this.state != null) {
            long startTime = System.currentTimeMillis();
            gui.clear(); // clear the screen
            state.step(this, gui, startTime); // run the logic
            gui.refresh(); //show the changes
            long elapsedTime = System.currentTimeMillis() - startTime;
            long sleepTime = frameTime - elapsedTime; // wait to maintain FPS
            if (sleepTime > 0) {
                try {
                    Thread.sleep(sleepTime);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        gui.close();
    }

    // Allows states to change the current state (e.g., Menu -> Game)
    public void setState(State state) {
        this.state = state;
    }
}
