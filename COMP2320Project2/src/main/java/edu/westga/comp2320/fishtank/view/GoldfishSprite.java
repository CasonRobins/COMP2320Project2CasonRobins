package edu.westga.comp2320.fishtank.view;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * A simple goldfish sprite.
 */
public class GoldfishSprite extends FishSprite {

    private static final double WIDTH = 60;
    private static final double HEIGHT = 30;

    /**
     * Constructor
     */
    public GoldfishSprite() {
        this.setWidth(WIDTH);
        this.setHeight(HEIGHT);
        this.draw();
    }

    /**
     * Draws the goldfish
     */
    @Override
    public void draw() {
        GraphicsContext gc = this.getGraphicsContext2D();

        // Body
        gc.setFill(Color.ORANGE);
        gc.fillOval(0, 0, WIDTH, HEIGHT);

        // Eye
        gc.setFill(Color.BLACK);
        gc.fillOval(WIDTH - 15, 10, 5, 5);

        // Tail
        gc.setFill(Color.ORANGE);
        gc.fillPolygon(
                new double[]{0, -15, 0},
                new double[]{HEIGHT / 2, 0, HEIGHT},
                3
        );
    }

    /**
     * Flips direction
     */
    @Override
    public void changeDirection() {
        GraphicsContext gc = this.getGraphicsContext2D();
        gc.clearRect(0, 0, this.getWidth(), this.getHeight());
        gc.save();
        gc.translate(this.getWidth(), 0);
        gc.scale(-1, 1);
        this.draw();
    }

    /**
     * Returns type
     */
    @Override
    public String getType() {
        return "Goldfish";
    }
}