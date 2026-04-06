package edu.westga.comp2320.fishtank.model;

import edu.westga.comp2320.fishtank.view.FishSprite;
import edu.westga.comp2320.fishtank.view.TigerSharkSprite;
import edu.westga.comp2320.fishtank.view.GoldfishSprite;
import edu.westga.comp2320.fishtank.view.Water;

import java.util.Random;

/**
 * Class Fish maintains a fish in the fish tank.
 */
public class Fish {

    private static final int X_MOVEMENT = 5;
    private static final int Y_MOVEMENT = 5;

    private static final String[] NAMES = {
            "Nemo", "Dory", "Marlin", "Bubbles", "Finley",
            "Splash", "Coral", "Ariel", "Flounder", "Blue",
            "Shadow", "Flash", "Goldie", "Sunny", "Wave",
            "Pebble", "River", "Skye", "Storm", "Tide"
    };

    private FishSprite sprite;
    private Random rand;
    private String name;
    private int age;

    /**
     * Instantiates a new fish.
     */
    public Fish() {
        this.rand = new Random();

        // RANDOM TYPE
        if (this.rand.nextBoolean()) {
            this.sprite = new TigerSharkSprite();
        } else {
            this.sprite = new GoldfishSprite();
        }

        // RANDOM NAME
        this.name = NAMES[this.rand.nextInt(NAMES.length)];

        // RANDOM AGE 0–10
        this.age = this.rand.nextInt(11);

        int startingX = Water.TANK_WIDTH / 2 - (int) (this.getWidth() / 2);
        int startingY = Water.TANK_HEIGHT / 2 - (int) (this.getHeight() / 2);

        this.sprite.setLayoutX(startingX);
        this.sprite.setLayoutY(startingY);
    }

    public FishSprite getSprite() {
        return this.sprite;
    }

    public double getWidth() {
        return this.sprite.getWidth();
    }

    public double getHeight() {
        return this.sprite.getHeight();
    }

    public void update() {
        double newX = this.sprite.getLayoutX() + (this.rand.nextInt(3) - 1) * X_MOVEMENT;
        double newY = this.sprite.getLayoutY() + (this.rand.nextInt(3) - 1) * Y_MOVEMENT;

        this.sprite.setLayoutX(newX);
        this.sprite.setLayoutY(newY);
    }

    /**
     * String output for fish
     */
    @Override
    public String toString() {
        return this.name + " (" + this.sprite.getType() + ", Age: " + this.age + ")";
    }
}