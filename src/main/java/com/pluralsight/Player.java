package com.pluralsight;

public class Player {
    private String name;
    private int score;
    private int handSize;
    private boolean isOver21;

    public Player(String name){
        this.name = name;
        this.score = 0;
        this.isOver21 = false;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void isOver21(boolean isOver21) {
        this.isOver21 = isOver21;
    }

    public void setHandSize(int handSize) {
        this.handSize = handSize;
    }
}
