package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.controller.menu.MenuController;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.menu.Menu;
import com.t11g04.cluedo.viewer.menu.MenuViewer;

import java.io.IOException;

public class MenuState extends State<Menu> {
    private MenuViewer viewer;
    private final MenuController controller;

    public MenuState(Menu model) {
        super(model);
        this.viewer = new MenuViewer(model);
        this.controller = new MenuController(model);
    }

    @Override
    public void step(Game game, GUI gui, long time) throws IOException {
        KeyStroke key = gui.getNextAction(); // get input from the user
        if (handleWindowClose(game, key)) return;
        controller.step(game, key, time);
        viewer.draw(gui);
    }
}
