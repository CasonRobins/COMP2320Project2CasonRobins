package edu.westga.comp2320.fishtank;

import edu.westga.comp2320.fishtank.model.Fish;
import edu.westga.comp2320.fishtank.model.TankManager;
import edu.westga.comp2320.fishtank.view.Water;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Sets up the tank and starts the fishtank animation.
 *
 * @author COMP2320
 */
public class FishtankApp extends Application {
    private static final String WINDOW_TITLE = "Fishtank Animation by ";
    private static final String YOUR_NAME = "Your Name";
    private static final long WAIT_TIME_IN_NANOS = 100000000; // 0.1 seconds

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

        this.tankManager.addFishToTank();
        Fish fish = this.tankManager.getFish();
        root.getChildren().add(fish.getSprite());

        TextArea tankSummary = new TextArea();
        tankSummary.setEditable(false);
        String output = "Tank Summary";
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
                    FishtankApp.this.tankManager.update();
                }
            }
        };
    }

    /**
     * The main method - entry point for the program.
     *
     * @param args the arguments - not used
     * @pre none
     * @post none
     */
    static void main(String[] args) {
        launch(args);
    }
}
