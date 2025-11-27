package com.t11g04.cluedo.model.game;

import com.t11g04.cluedo.model.game.items.Card;
import java.util.ArrayList;
import java.util.List;

public class Notebook {
     private final List<Card> hand; // Cards given for free at start
     private final List<Card> seenCards; // Cards found on map


     public Notebook(){
        this.hand = new ArrayList<>();
        this.seenCards = new ArrayList<>();
     }

     public void addCard(Card card){
        if(!hand.contains(card)){
            hand.add(card);
        }
        markAsSeen(card);
     }

     public void markAsSeen(Card card){
        if(!seenCards.contains(card)){
            seenCards.add(card);
        }
     }

     public List<Card> getHand(){
        return hand;
     }

     public List<Card> getSeenCards(){
        return seenCards;
     }

     public boolean hasSeen(Card card){
        return seenCards.contains(card);
     }
}
