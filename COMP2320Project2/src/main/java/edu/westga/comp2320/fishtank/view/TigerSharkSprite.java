package edu.westga.comp2320.fishtank.view;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import java.util.Arrays;

public class TigerSharkSprite extends FishSprite {

    private static final int EYE_X_POSITION = 95;
    private static final int EYE_Y_POSITION = 17;
    private static final int EYE_SIZE = 5;

    private static final double[] X_COORDINATES = new double[]{0, 30, 40, 50, 60, 70, 90, 100, 115, 30, 0, 15};
    private static final double[] Y_COORDINATES = new double[]{5, 15, 10, 7, 0, 7, 12, 15, 22, 25, 25, 15};

    private static final double[] STRIPE_X_COORDINATES = new double[]{50, 60, 90, 70};
    private static final double[] STRIPE_Y_COORDINATES = new double[]{7, 0, 40, 43};

    public TigerSharkSprite() {
        double width = Arrays.stream(X_COORDINATES).max().orElse(0);
        double height = Arrays.stream(Y_COORDINATES).max().orElse(0);
        this.setWidth(width);
        this.setHeight(height);

        this.draw();
    }

    @Override
    public String getType() {
        return "Tiger Shark";
    }

    @Override
    public void changeDirection() {
        GraphicsContext gc = this.getGraphicsContext2D();
        gc.clearRect(0, 0, this.getWidth(), this.getHeight());
        gc.save();
        gc.translate(this.getWidth(), 0);
        gc.scale(-1, 1);
        this.draw();
    }

    @Override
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