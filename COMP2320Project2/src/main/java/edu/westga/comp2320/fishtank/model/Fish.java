package edu.westga.comp2320.fishtank.model;

import java.util.Random;

import edu.westga.comp2320.fishtank.view.TigerSharkSprite;
import edu.westga.comp2320.fishtank.view.Water;

/**
 * Class Fish maintains a fish in the fish tank.
 *
 * @author COMP2320
 */
public class Fish {
    private static final int X_MOVEMENT = 5;
    private static final int Y_MOVEMENT = 5;

    private TigerSharkSprite sprite;
    private Random rand;

    /**
     * Instantiates a new fish.
     */
    public Fish() {
        this.rand = new Random();
        this.sprite = new TigerSharkSprite();

        int startingX = Water.TANK_WIDTH / 2 - (int) (this.getWidth() / 2);
        int startingY = Water.TANK_HEIGHT / 2 - (int) (this.getHeight() / 2);

        this.sprite.setLayoutX(startingX);
        this.sprite.setLayoutY(startingY);
    }

    /**
     * Has the fish swim by moving the fish to a new position.
     *
     * @pre none
     * @post none
     */
    public void move() {
        int xMovement = this.rand.nextInt(X_MOVEMENT + 1) + X_MOVEMENT;
        int yMovement = this.rand.nextInt(2 * Y_MOVEMENT + 1) - Y_MOVEMENT;

        this.sprite.setLayoutX(this.sprite.getLayoutX() + xMovement);
        this.sprite.setLayoutY(this.sprite.getLayoutY() + yMovement);
    }

    /**
     * Gets the sprite (view) of the fish.
     *
     * @return the sprite
     * @pre none
     * @post none
     */
    public TigerSharkSprite getSprite() {
        return this.sprite;
    }

    /**
     * Gets the width of the fish.
     *
     * @return the width of the fish
     * @pre none
     * @post none
     */
    public double getWidth() {
        return this.sprite.getWidth();
    }

    /**
     * Gets the height of the fish.
     *
     * @return the height of the fish.
     * @pre none
     * @post none
     */
    public double getHeight() {
        return this.sprite.getHeight();
    }

    @Override
    public String toString() {
        return this.sprite.getClass().getSimpleName();
    }
}
