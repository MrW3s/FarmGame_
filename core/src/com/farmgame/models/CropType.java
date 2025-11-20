package com.farmgame.models;

public enum CropType {
    TULIP("Tulip", 10, 3.0f),
    ROSE("Rose", 15, 4.5f),
    SUNFLOWER("Sunflower", 20, 6.0f);

    private final String name;
    private final int points;
    private final float growthTime; // in seconds

    CropType(String name, int points, float growthTime) {
        this.name = name;
        this.points = points;
        this.growthTime = growthTime;
    }

    public String getName() {
        return name;
    }

    public int getPoints() {
        return points;
    }

    public float getGrowthTime() {
        return growthTime;
    }
}
