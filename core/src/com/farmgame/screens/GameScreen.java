package com.farmgame.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.farmgame.FarmGame;
import com.farmgame.models.*;

public class GameScreen implements Screen {
    private final FarmGame game;
    private OrthographicCamera camera;
    private ShapeRenderer shapeRenderer;

    private Farm farm;
    private Player player;

    private static final int FARM_WIDTH = 8;
    private static final int FARM_HEIGHT = 6;
    private static final float PLOT_SIZE = 64f;

    private CropType selectedCropType = CropType.TULIP;

    public GameScreen(final FarmGame game) {
        this.game = game;

        camera = new OrthographicCamera();
        camera.setToOrtho(false, 1280, 720);

        shapeRenderer = new ShapeRenderer();

        farm = new Farm(FARM_WIDTH, FARM_HEIGHT);
        player = new Player();
    }

    @Override
    public void render(float delta) {
        // Update game logic
        farm.update(delta);

        // Handle input
        handleInput();

        // Clear screen
        Gdx.gl.glClearColor(0.6f, 0.8f, 0.5f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();

        // Render farm
        renderFarm();

        // Render UI
        renderUI();
    }

    private void handleInput() {
        if (Gdx.input.justTouched()) {
            Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(touchPos);

            // Calculate which plot was clicked
            int plotX = (int) ((touchPos.x - 100) / PLOT_SIZE);
            int plotY = (int) ((touchPos.y - 100) / PLOT_SIZE);

            FarmPlot plot = farm.getPlot(plotX, plotY);
            if (plot != null) {
                // Left click to plant/harvest, right click to till
                if (Gdx.input.isButtonPressed(Input.Buttons.RIGHT)) {
                    plot.till();
                } else {
                    if (!plot.hasCrop() && plot.isTilled()) {
                        plot.plant(selectedCropType);
                    } else if (plot.hasCrop() && plot.getCrop().isFullyGrown()) {
                        Crop harvested = plot.harvest();
                        if (harvested != null) {
                            player.addPoints(harvested.getType().getPoints());
                            Gdx.app.log("Harvest", "Harvested " + harvested.getType().getName() +
                                       " for " + harvested.getType().getPoints() + " points!");
                        }
                    }
                }
            }
        }

        // Number keys to select crop type
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_1)) {
            selectedCropType = CropType.TULIP;
        } else if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_2)) {
            selectedCropType = CropType.ROSE;
        } else if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_3)) {
            selectedCropType = CropType.SUNFLOWER;
        }
    }

    private void renderFarm() {
        shapeRenderer.setProjectionMatrix(camera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        for (int x = 0; x < farm.getWidth(); x++) {
            for (int y = 0; y < farm.getHeight(); y++) {
                FarmPlot plot = farm.getPlot(x, y);
                float screenX = 100 + x * PLOT_SIZE;
                float screenY = 100 + y * PLOT_SIZE;

                // Draw plot background
                if (plot.isTilled()) {
                    shapeRenderer.setColor(new Color(0.4f, 0.3f, 0.2f, 1)); // Brown for tilled
                } else {
                    shapeRenderer.setColor(new Color(0.3f, 0.6f, 0.3f, 1)); // Green for grass
                }
                shapeRenderer.rect(screenX, screenY, PLOT_SIZE - 2, PLOT_SIZE - 2);

                // Draw crop
                if (plot.hasCrop()) {
                    Crop crop = plot.getCrop();
                    Color cropColor;
                    switch (crop.getType()) {
                        case TULIP:
                            cropColor = new Color(1, 0.4f, 0.7f, 1); // Pink
                            break;
                        case ROSE:
                            cropColor = new Color(0.9f, 0.1f, 0.1f, 1); // Red
                            break;
                        case SUNFLOWER:
                            cropColor = new Color(1, 0.9f, 0.2f, 1); // Yellow
                            break;
                        default:
                            cropColor = Color.WHITE;
                    }

                    float size = PLOT_SIZE * 0.6f * crop.getGrowthProgress();
                    float offset = (PLOT_SIZE - size) / 2;
                    shapeRenderer.setColor(cropColor);
                    shapeRenderer.circle(screenX + PLOT_SIZE / 2, screenY + PLOT_SIZE / 2, size / 2);
                }
            }
        }

        shapeRenderer.end();

        // Draw grid lines
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.BLACK);
        for (int x = 0; x <= farm.getWidth(); x++) {
            float lineX = 100 + x * PLOT_SIZE;
            shapeRenderer.line(lineX, 100, lineX, 100 + farm.getHeight() * PLOT_SIZE);
        }
        for (int y = 0; y <= farm.getHeight(); y++) {
            float lineY = 100 + y * PLOT_SIZE;
            shapeRenderer.line(100, lineY, 100 + farm.getWidth() * PLOT_SIZE, lineY);
        }
        shapeRenderer.end();
    }

    private void renderUI() {
        game.batch.setProjectionMatrix(camera.combined);
        game.batch.begin();

        // Draw points
        game.font.setColor(Color.WHITE);
        game.font.draw(game.batch, "Points: " + player.getPoints(), 10, 710);

        // Draw selected crop
        game.font.draw(game.batch, "Selected: " + selectedCropType.getName() +
                      " (" + selectedCropType.getPoints() + " pts)", 10, 690);

        // Draw instructions
        game.font.draw(game.batch, "Right-click: Till land", 10, 670);
        game.font.draw(game.batch, "Left-click: Plant/Harvest", 10, 650);
        game.font.draw(game.batch, "1/2/3: Select crop type", 10, 630);

        game.batch.end();
    }

    @Override
    public void show() {
        Gdx.app.log("GameScreen", "Game screen shown");
    }

    @Override
    public void resize(int width, int height) {
        camera.viewportWidth = width;
        camera.viewportHeight = height;
        camera.update();
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {
        shapeRenderer.dispose();
    }
}
