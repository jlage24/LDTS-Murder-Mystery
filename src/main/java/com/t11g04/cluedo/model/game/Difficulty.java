package com.t11g04.cluedo.model.game;

public enum Difficulty {
    EASY(5),
    NORMAL(3),
    HARD(1);

    private final int culpritCooldown;

    Difficulty(int culpritCooldown){
        this.culpritCooldown = culpritCooldown;
    }

    public int getCulpritCooldown(){
        return culpritCooldown;
    }
}
