package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Arena;
import com.t11g04.cluedo.model.menu.Menu;
import com.t11g04.cluedo.viewer.menu.InstructionsViewer;

import java.io.IOException;

public class InstructionsState extends State<Void> {
    private final InstructionsViewer viewer;
    private final Arena previousArena;

    public InstructionsState() {
        super(null);
        this.viewer = new InstructionsViewer();
        this.previousArena = null;
    }

    public InstructionsState(Arena arena) {
        super(null);
        this.viewer = new InstructionsViewer();
        this.previousArena = arena;
    }

    @Override
    public void step(Game game, GUI gui, long time) throws IOException {
        KeyStroke key = gui.getNextAction();
        if (handleWindowClose(game, key)) return;
        // Press ESC or ENTER to return to menu
        if (key != null && (key.getKeyType() == KeyType.Escape ||
                key.getKeyType() == KeyType.Enter)) {
            if (previousArena != null) {
                game.setState(new GameState(previousArena));
            } else {
                game.setState(new MenuState(new Menu()));
            }
        }
        viewer.draw(gui);
    }
}
