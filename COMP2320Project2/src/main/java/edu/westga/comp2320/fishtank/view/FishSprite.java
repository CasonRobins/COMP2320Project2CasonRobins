package edu.westga.comp2320.fishtank.view;

import javafx.scene.canvas.Canvas;

public abstract class FishSprite extends Canvas {

    public abstract void changeDirection();

    public abstract void draw();

    public abstract String getType();
}