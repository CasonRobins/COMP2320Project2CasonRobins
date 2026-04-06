package edu.westga.comp2320.fishtank.view;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 * Class Water represents the water in a fishtank.
 *
 * @author COMP2320
 */
public class Water extends Rectangle {
    /**
     * Specifies the width of the fishtank.
     */
    public static final int TANK_WIDTH = 750;
    /**
     * Specifies the height of the fishtank.
     */
    public static final int TANK_HEIGHT = 450;

    /**
     * Instantiates a new water object.
     *
     * @pre none
     * @post none
     */
    public Water() {
        super(0, 0, TANK_WIDTH, TANK_HEIGHT);
        this.setFill(Color.BLUE);
    }

}
