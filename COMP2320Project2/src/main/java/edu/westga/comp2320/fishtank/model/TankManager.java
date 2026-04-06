package edu.westga.comp2320.fishtank.model;

/**
 * Class TankManager stores and manages the fish and any other object
 * that can be placed in the tank.
 *
 * @author COMP2320
 */
public class TankManager {

    private Fish fish;

    /**
     * Instantiates a new tank manager.
     *
     * @pre none
     * @post none
     */
    public TankManager() {
    }

    /**
     * Adds a fish to the tank.
     *
     * @pre none
     * @post getFish() != null
     */
    public void addFishToTank() {
        this.fish = new Fish();
    }

    /**
     * Has the fish in the tank move.
     *
     * @pre none
     * @post none
     */
    public void update() {
        this.fish.move();
    }

    /**
     * Gets the collection of fish.
     *
     * @return the fish
     * @pre none
     * @post none
     */
    public Fish getFish() {
        return this.fish;
    }
}
