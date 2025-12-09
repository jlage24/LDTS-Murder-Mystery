package com.t11g04.cluedo.model.game.elements;

public class Player extends Element{
    private int stepsTaken;

    public Player(int x, int y){
        super(x, y);
        this.stepsTaken = 0;
    }

    public void incrementSteps(){
        this.stepsTaken++;
    }

    public int getStepsTaken(){
        return stepsTaken;
    }

    public void resetSteps(){
        this.stepsTaken = 0;
    }
}
