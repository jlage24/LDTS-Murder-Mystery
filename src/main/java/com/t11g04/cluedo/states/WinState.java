package com.t11g04.cluedo.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t11g04.cluedo.Game;
import com.t11g04.cluedo.gui.GUI;
import java.io.IOException;

public class WinState {
    public class WinState extends State<Object> {
        public WinState(){
            super(null); // No model needed for this simple state
        }

        @Override
        public void step(Game game, GUI gui, long time) throws IOException{
            gui.drawText(30, 15, "YOU SOLVED THE CASE!", "#00FF00");
            gui.drawText(25, 18, "Congratulations, Detective!", "#FFFFFF");
            gui.drawText(28, 22, "Press ENTER to Exit", "#AAAAAA");

            KeyStroke key = gui.getNextAction();
            if (key != null && key.getKeyType() == KeyType.Enter){
                game.setState(null); // End game
            }
        }
    }
}
