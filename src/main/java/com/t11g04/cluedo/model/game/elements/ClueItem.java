package com.t11g04.cluedo.model.game.elements;

import com.t11g04.cluedo.model.game.items.Card;

public class ClueItem extends Element {
    private final Card card;

    public ClueItem(int x, int y, Card card) {
        super(x, y);
        this.card = card;
    }

    public Card getCard() {
        return card;
    }
}
