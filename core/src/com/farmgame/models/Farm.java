package com.farmgame.models;

public class Farm {
    private FarmPlot[][] plots;
    private int width;
    private int height;

    public Farm(int width, int height) {
        this.width = width;
        this.height = height;
        this.plots = new FarmPlot[width][height];

        // Initialize all plots
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                plots[x][y] = new FarmPlot(x, y);
            }
        }
    }

    public void update(float deltaTime) {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                plots[x][y].update(deltaTime);
            }
        }
    }

    public FarmPlot getPlot(int x, int y) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            return plots[x][y];
        }
        return null;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
