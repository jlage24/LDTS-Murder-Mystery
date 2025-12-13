package com.t11g04.cluedo.model.game.elements;

import com.t11g04.cluedo.model.Position;

public class Culprit extends Element{
    private int moveCooldown; // How many frames to wait between moves (smaller = faster)
    private int cooldownCounter; // Counts frames since the last movement

    public Culprit (int x, int y, int moveCooldown){
        super(x, y);
        this.moveCooldown = moveCooldown;
        this.cooldownCounter = 0;
    }

    public boolean shouldMove(){
        cooldownCounter++;
        if (cooldownCounter >= moveCooldown){
            cooldownCounter = 0;
            return true;
        }
        return false;
    }

    public int getMoveCooldown(){
        return moveCooldown;
    }

    public void setMoveCooldown(int moveCooldown){
        this.moveCooldown = moveCooldown;
    }

    @Override
    public char getSymbol(){
        return 'C';
    }
}
