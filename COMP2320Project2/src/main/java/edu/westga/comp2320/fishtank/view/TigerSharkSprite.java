package edu.westga.comp2320.fishtank.view;

import java.util.Arrays;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * Class SharkSprite represents the drawing of a shark.
 *
 * @author COMP2320
 */
public class TigerSharkSprite extends Canvas {
    private static final int EYE_X_POSITION = 95;
    private static final int EYE_Y_POSITION = 17;
    private static final int EYE_SIZE = 5;

    private static final double[] X_COORDINATES = new double[]{0, 30, 40, 50, 60, 70, 90, 100, 115, 130, 115, 100, 90, 70, 60, 50, 40,
            30, 0, 15};
    private static final double[] Y_COORDINATES = new double[]{5, 15, 10, 7, 0, 7, 12, 15, 22, 25, 28, 35, 40, 43, 50, 43, 40, 35, 45,
            25};
    private static final double[] STRIPE_X_COORDINATES = new double[]{50, 60, 90, 70};
    private static final double[] STRIPE_Y_COORDINATES = new double[]{7, 0, 40, 43};

    /**
     * Instantiates a new shark sprite.
     *
     * @pre none
     * @post the drawing of a right-facing shark is created
     */
    public TigerSharkSprite() {
        double width = Arrays.stream(X_COORDINATES).max().orElse(Double.NaN);
        double height = Arrays.stream(Y_COORDINATES).max().orElse(Double.NaN);
        this.setWidth(width);
        this.setHeight(height);

        this.draw();
    }

    /**
     * Gets the type of fish.
     *
     * @return the type of fish
     */
    public String getType() {
        return "Tiger Shark";
    }

    /**
     * Changes the direction the fish is facing.
     */
    public void changeDirection() {
        GraphicsContext gc = this.getGraphicsContext2D();
        gc.clearRect(0, 0, this.getWidth(), this.getHeight());
        gc.save();
        gc.translate(this.getWidth(), 0);
        gc.scale(-1, 1);
        this.draw();
    }

    /**
     * Draws the shark.
     *
     * @pre none
     * @post none
     */
    public void draw() {
        this.drawBody();
        this.drawEye();
        this.drawStripe();
    }

    private void drawEye() {
        GraphicsContext gc = this.getGraphicsContext2D();
        gc.setFill(Color.RED);
        gc.fillOval(EYE_X_POSITION, EYE_Y_POSITION, EYE_SIZE, EYE_SIZE);
    }

    private void drawBody() {
        GraphicsContext gc = this.getGraphicsContext2D();
        gc.setFill(Color.GRAY);
        gc.fillPolygon(X_COORDINATES, Y_COORDINATES, X_COORDINATES.length);
    }

    private void drawStripe() {
        GraphicsContext gc = this.getGraphicsContext2D();
        gc.setFill(Color.RED);
        gc.fillPolygon(STRIPE_X_COORDINATES, STRIPE_Y_COORDINATES, STRIPE_X_COORDINATES.length);
    }
}
