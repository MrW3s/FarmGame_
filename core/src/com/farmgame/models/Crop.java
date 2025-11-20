package com.farmgame.models;

public class Crop {
    private CropType type;
    private float timeGrowing;
    private boolean isFullyGrown;

    public Crop(CropType type) {
        this.type = type;
        this.timeGrowing = 0;
        this.isFullyGrown = false;
    }

    public void update(float deltaTime) {
        if (!isFullyGrown) {
            timeGrowing += deltaTime;
            if (timeGrowing >= type.getGrowthTime()) {
                isFullyGrown = true;
            }
        }
    }

    public boolean isFullyGrown() {
        return isFullyGrown;
    }

    public CropType getType() {
        return type;
    }

    public float getGrowthProgress() {
        return Math.min(1.0f, timeGrowing / type.getGrowthTime());
    }
}
