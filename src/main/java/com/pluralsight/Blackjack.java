package com.pluralsight;

import java.util.Scanner;

public class Blackjack {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many players will be playing this game?");
        int playerCount = scanner.nextInt();
        scanner.nextLine();
        Deck standardDeck = new Deck();
        standardDeck.shuffle();
        int playersNotDealtTo = playerCount;

        for (int i = playersNotDealtTo; i > 0; i--) {
//            String handName = "playerHand" + i;
            Hand playerHand = new Hand();
            playerHand.deal(standardDeck.deal());
            playerHand.deal(standardDeck.deal());
            --playersNotDealtTo;
            playerHand.print();
        }

    }
}
