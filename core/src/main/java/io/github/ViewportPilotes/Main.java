package io.github.ViewportPilotes;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class Main extends ApplicationAdapter {

    private ShapeRenderer shapeRenderer;
    private FitViewport viewport;

    private final float WORLD_WIDTH = 8f;
    private final float WORLD_HEIGHT = 5f;

    private float ballX = 4f;
    private float ballY = 2.5f;
    private float ballRadius = 0.5f;

    private float speedX = 3f;
    private float speedY = 2f;

    @Override
    public void create() {
        shapeRenderer = new ShapeRenderer();
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT);
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();

        update(delta);
        draw();
    }

    private void update(float delta) {
        ballX += speedX * delta;
        ballY += speedY * delta;

        if (ballX - ballRadius <= 0) {
            ballX = ballRadius;
            speedX *= -1;
        }

        if (ballX + ballRadius >= WORLD_WIDTH) {
            ballX = WORLD_WIDTH - ballRadius;
            speedX *= -1;
        }

        if (ballY - ballRadius <= 0) {
            ballY = ballRadius;
            speedY *= -1;
        }

        if (ballY + ballRadius >= WORLD_HEIGHT) {
            ballY = WORLD_HEIGHT - ballRadius;
            speedY *= -1;
        }
    }

    private void draw() {
        Gdx.gl.glClearColor(0.05f, 0.05f, 0.20f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        viewport.apply();
        shapeRenderer.setProjectionMatrix(viewport.getCamera().combined);

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.RED);
        shapeRenderer.circle(ballX, ballY, ballRadius, 64);
        shapeRenderer.end();
    }

    @Override
    public void dispose() {
        shapeRenderer.dispose();
    }
}
