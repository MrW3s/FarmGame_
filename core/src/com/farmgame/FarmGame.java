package com.farmgame;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.farmgame.screens.GameScreen;

public class FarmGame extends Game {
    public SpriteBatch batch;
    public BitmapFont font;

    @Override
    public void create() {
        batch = new SpriteBatch();
        font = new BitmapFont(); // Use libGDX's default font

        Gdx.app.log("FarmGame", "Game created successfully!");

        // Start with the main game screen
        this.setScreen(new GameScreen(this));
    }

    @Override
    public void render() {
        super.render(); // Important! This calls the screen's render method
    }

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
    }
}
