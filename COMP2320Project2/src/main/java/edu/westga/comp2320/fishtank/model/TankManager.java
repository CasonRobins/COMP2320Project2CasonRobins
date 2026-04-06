package edu.westga.comp2320.fishtank.model;

import java.util.List;
import java.util.ArrayList;

/**
 * Class TankManager stores and manages the fish and any other object
 * that can be placed in the tank.
 *
 * @author COMP2320
 */
public class TankManager {

    private List<Fish> fishList;

    /**
     * Instantiates a new tank manager.
     *
     * @pre none
     * @post none
     */
    public TankManager() {
        this.fishList = new ArrayList<>();
    }

    /**
     * Adds fish to the tank.
     *
     * @pre none
     * @post getFish() != null
     */
    public void addFishToTank(int numberOfFish) {
        for (int i = 0; i < numberOfFish; i++) {
            this.fishList.add(new Fish());
        }
    }

    /**
     * Has the fish in the tank move.
     *
     * @pre none
     * @post none
     */
    public void update() {
        for (Fish fish : this.fishList) {
            fish.update();
        }
    }

    /**
     * Gets the collection of fish.
     *
     * @return the fish
     * @pre none
     * @post none
     */
    public List<Fish> getFish() {
        return this.fishList;
    }
}