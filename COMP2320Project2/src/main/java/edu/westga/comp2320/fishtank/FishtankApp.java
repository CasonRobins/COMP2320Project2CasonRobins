package edu.westga.comp2320.fishtank;

import edu.westga.comp2320.fishtank.model.Fish;
import edu.westga.comp2320.fishtank.model.TankManager;
import edu.westga.comp2320.fishtank.view.Water;
import edu.westga.comp2320.fishtank.view.output.OutputFormatter;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Sets up the tank and starts the fishtank animation.
 */
public class FishtankApp extends Application {

    private static final String WINDOW_TITLE = "Fishtank Animation by ";
    private static final String YOUR_NAME = "Cason Robins";
    private static final long WAIT_TIME_IN_NANOS = 100000000;

    private TankManager tankManager = new TankManager();

    @Override
    public void start(Stage primaryStage) {
        try {
            Scene scene = this.setupTankAndGui();
            primaryStage.setScene(scene);
            primaryStage.setTitle(WINDOW_TITLE + YOUR_NAME);
            primaryStage.show();

            AnimationTimer timer = this.setupAnimationTimer();
            timer.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Scene setupTankAndGui() {

        Group root = new Group();
        Scene scene = new Scene(root);

        VBox vbox = new VBox();
        Water water = new Water();

        vbox.getChildren().add(water);
        root.getChildren().add(vbox);

        // Add 4 fish
        this.tankManager.addFishToTank(4);

        // Add fish sprites to screen
        for (Fish fish : this.tankManager.getFish()) {
            root.getChildren().add(fish.getSprite());
        }

        // ✅ THIS IS THE IMPORTANT PART (SUMMARY)
        TextArea tankSummary = new TextArea();
        tankSummary.setEditable(false);

        OutputFormatter formatter = new OutputFormatter(this.tankManager);
        String output = formatter.getSummary();

        tankSummary.setText(output);

        vbox.getChildren().add(tankSummary);

        return scene;
    }

    private AnimationTimer setupAnimationTimer() {

        return new AnimationTimer() {

            private long lastUpdate = 0;

            @Override
            public void handle(long currentTime) {
                if (currentTime - this.lastUpdate >= WAIT_TIME_IN_NANOS) {
                    this.lastUpdate = currentTime;
                    tankManager.update();
                }
            }
        };
    }

    public static void main(String[] args) {
        launch();
    }
}