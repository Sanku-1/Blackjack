package com.pluralsight;

import java.util.ArrayList;

public class Hand {
    private ArrayList<Card> cards;

    public Hand() {
        cards = new ArrayList<>();
    }

    // A Card is dealt to the Hand and the Hand is responsible
    // to store the card
    public void deal(Card card) {
        cards.add(card);
    }

    public int getSize() {
        return cards.size();
    }

    // The Hand uses the methods of each card to determine
    // the value of each card - and adds up all values
    public int getValue() {
        int value = 0;
        int valueBust = 0;

        for (Card card : cards) {
            card.flip(); // turn the card over to see the value
            value += card.getPointValue();
            card.flip(); // hide the card again
        }

        if (value > 21) {
            for (Card card : cards) {
                card.flip(); // turn the card over to see the value
                if (!card.getValue().equals("A")) {
                    valueBust += card.getPointValue();
                    card.flip();
                } else {
                    valueBust += 1;
                    card.flip();
                }
            }
        }

        if (valueBust != 0) {
            value = valueBust;
        }
        return value;
    }

    public void print() {
        System.out.println("Cards in Hand:");
        for (Card card : cards) {
            card.flip();
            System.out.println(card.getValue() + " of " + card.getSuit());
            card.flip();
        }
    }
}

