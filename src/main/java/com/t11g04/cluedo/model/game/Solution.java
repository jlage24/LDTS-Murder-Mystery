package com.t11g04.cluedo.model.game;

import com.t11g04.cluedo.model.game.items.Room;
import com.t11g04.cluedo.model.game.items.Suspect;
import com.t11g04.cluedo.model.game.items.Weapon;


public class Solution {
    private final Suspect murderer;
    private final Weapon weapon;
    private final Room scene;

    public Solution(Suspect m, Weapon w, Room r){
        this.murderer = m;
        this.weapon = w;
        this.scene = r;
    }

    public Suspect getMurderer() {
        return murderer;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public Room getScene() {
        return scene;
    }

    public boolean check(Suspect s, Weapon w, Room r){
        return murderer == s && weapon == w && scene == r;
    }
}
