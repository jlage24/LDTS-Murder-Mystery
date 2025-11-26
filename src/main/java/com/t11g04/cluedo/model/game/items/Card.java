package com.t11g04.cluedo.model.game.items;

public class Card {
    public enum Type { SUSPECT, WEAPON, ROOM };

    private final String name;
    private final Type type;

    public Card(Suspect suspect) {
        this.name = suspect.name();
        this.type = Type.SUSPECT;
    }

    public Card(Weapon weapon) {
        this.name = weapon.name();
        this.type = Type.WEAPON;
    }

    public Card(Room room) {
        this.name = room.name();
        this.type = Type.ROOM;
    }

    public String getName() {
        return name;
    }

    public Type getType() {
        return type;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Card card = (Card) obj;
        return name.equals(card.name) && type == card.type;
    }
}
