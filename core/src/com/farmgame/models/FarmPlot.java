package com.farmgame.models;

public class FarmPlot {
    private int x;
    private int y;
    private Crop crop;
    private boolean isTilled;

    public FarmPlot(int x, int y) {
        this.x = x;
        this.y = y;
        this.crop = null;
        this.isTilled = false;
    }

    public void till() {
        this.isTilled = true;
    }

    public void plant(CropType cropType) {
        if (isTilled && crop == null) {
            crop = new Crop(cropType);
        }
    }

    public Crop harvest() {
        if (crop != null && crop.isFullyGrown()) {
            Crop harvestedCrop = crop;
            crop = null;
            isTilled = false;
            return harvestedCrop;
        }
        return null;
    }

    public void update(float deltaTime) {
        if (crop != null) {
            crop.update(deltaTime);
        }
    }

    public boolean hasCrop() {
        return crop != null;
    }

    public Crop getCrop() {
        return crop;
    }

    public boolean isTilled() {
        return isTilled;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
