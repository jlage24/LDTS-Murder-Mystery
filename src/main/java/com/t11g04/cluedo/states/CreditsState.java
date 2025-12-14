package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.menu.Menu;
import com.t11g04.cluedo.viewer.menu.CreditsViewer;

import java.io.IOException;

public class CreditsState extends State<Void> {
    private final CreditsViewer viewer;

    public CreditsState() {
        super(null);
        this.viewer = new CreditsViewer();
    }

    @Override
    public void step(Game game, GUI gui, long time) throws IOException {
        KeyStroke key = gui.getNextAction();
        if (handleWindowClose(game, key)) return;
        // Press ESC or ENTER to return to menu
        if (key != null && (key.getKeyType() == KeyType.Escape ||
                key.getKeyType() == KeyType.Enter)) {
            game.setState(new MenuState(new Menu()));
        }
        viewer.draw(gui);
    }
}
