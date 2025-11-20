package com.farmgame.models;

public class Player {
    private int points;

    public Player() {
        this.points = 0;
    }

    public void addPoints(int amount) {
        points += amount;
    }

    public boolean spendPoints(int amount) {
        if (points >= amount) {
            points -= amount;
            return true;
        }
        return false;
    }

    public int getPoints() {
        return points;
    }
}
