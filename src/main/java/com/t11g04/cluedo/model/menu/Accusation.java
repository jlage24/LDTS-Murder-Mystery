package com.t11g04.cluedo.model.menu;

import com.t11g04.cluedo.model.game.items.Room;
import com.t11g04.cluedo.model.game.items.Suspect;
import com.t11g04.cluedo.model.game.items.Weapon;

public class Accusation {
    private int suspectIndex = 0;
    private int weaponIndex = 0;
    private int roomIndex = 0;

    public void nextSuspect() {
        suspectIndex = (suspectIndex + 1) % Suspect.values().length;
    }

    public void prevSuspect() {
        suspectIndex = (suspectIndex - 1 + Suspect.values().length) % Suspect.values().length;
    }

    public void nextWeapon() {
        weaponIndex = (weaponIndex + 1) % Weapon.values().length;
    }

    public void prevWeapon() {
        weaponIndex = (weaponIndex - 1 + Weapon.values().length) % Weapon.values().length;
    }

    public void nextRoom() {
        roomIndex = (roomIndex + 1) % Room.values().length;
    }

    public void prevRoom() {
        roomIndex = (roomIndex - 1 + Room.values().length) % Room.values().length;
    }

    public Suspect getSelectedSuspect() {
        return Suspect.values()[suspectIndex];
    }

    public Weapon getSelectedWeapon() {
        return Weapon.values()[weaponIndex];
    }

    public Room getSelectedRoom() {
        return Room.values()[roomIndex];
    }
}
