package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import com.t11g04.cluedo.model.game.Solution;

import java.io.IOException;

public class LoseState extends State<Solution> {
    public LoseState(Solution solution){
        super (solution);
    }

    @Override
    public void step(Game game, GUI gui, long time) throws IOException{
        Solution solution = getModel();

        gui.drawText(35, 12, "WRONG!", "#FF0000");
        gui.drawText(25, 15, "The real culprit got away...", "#FFFFFF");

        gui.drawText(30, 18, "It was:", "#AAAAAA");
        gui.drawText(25, 19, solution.getMurderer().name(), "#FFD700");
        gui.drawText(25, 20, "with " + solution.getWeapon().name(), "#FFD700");
        gui.drawText(25, 21, "in " + solution.getScene().name(), "#FFD700");

        gui.drawText(28, 25, "Press ENTER to Exit", "#AAAAAA");

        KeyStroke key = gui.getNextAction();
        if (handleWindowClose(game, key)) return;
        if (key != null && key.getKeyType() == KeyType.Enter){
            game.setState(null);
        }

    }
}
