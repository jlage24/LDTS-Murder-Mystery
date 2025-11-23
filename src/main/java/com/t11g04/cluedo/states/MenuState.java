package com.t11g04.cluedo.states;

import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.menu.Menu;
import com.t11g04.cluedo.viewer.menu.MenuViewer;

public class MenuState extends State<Menu> {
    private MenuViewer viewer;

    public MenuState(Menu model) {
        super(model);
        this.viewer = new MenuViewer(model);
    }

    @Override
    public void step(Game game, GUI gui, long time) {
        viewer.draw(gui);
    }
}
