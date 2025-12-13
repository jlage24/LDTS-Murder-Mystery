package com.t11g04.cluedo.model.game;

public enum Difficulty {
    EASY("Easy", 5),
    NORMAL("Normal", 3),
    HARD("Hard", 1);

    private final String displayName;
    private final int culpritCooldown;

    Difficulty(String displayName, int culpritCooldown){
        this.displayName = displayName;
        this.culpritCooldown = culpritCooldown;
    }

    public String getDisplayName(){
        return displayName;
    }

    public int getCulpritCooldown(){
        return culpritCooldown;
    }

    public Difficulty next(){
        int nextIndex = (this.ordinal() + 1) % values().length;
        return values()[nextIndex];
    }

    public Difficulty previous(){
        int prevIndex = (this.ordinal() - 1 + values().length) % values().length;
        return values()[prevIndex];
    }
}
