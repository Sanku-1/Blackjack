package com.pluralsight;

import java.util.ArrayList;
import java.util.Scanner;

public class Blackjack {
    public static void main(String[] args) {
        ArrayList <Player> players = new ArrayList<>();;
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many players will be playing this game?");
        int playerCount = scanner.nextInt();
        scanner.nextLine();
        Deck standardDeck = new Deck();
        standardDeck.shuffle();
        int playersNotDealtTo = -playerCount;

        for (int i = playersNotDealtTo; i < 0; i++) {
            System.out.println("Please enter the name of player " + (i + playerCount + 1) + ":");
            Player playerInput = new Player(scanner.nextLine());
            players.add(playerInput);
            Hand playerHand = new Hand();
            playerHand.deal(standardDeck.deal());
            playerHand.deal(standardDeck.deal());
            playerInput.setScore(playerHand.getValue());
            playerInput.setHandSize(playerHand.getSize());
            playerHand.print();
            System.out.println("Score: " + playerHand.getValue() + "\n");
        }


    }
}
