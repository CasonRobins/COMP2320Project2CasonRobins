package edu.westga.comp2320.fishtank.view.output;

import edu.westga.comp2320.fishtank.model.Fish;
import edu.westga.comp2320.fishtank.model.TankManager;

public class OutputFormatter {

    private TankManager tankManager;

    public OutputFormatter(TankManager tankManager) {
        this.tankManager = tankManager;
    }

    public String getSummary() {
        String output = "Tank summary:\n\n";

        output += "Number of Fish: " + this.tankManager.getFish().size() + "\n\n";

        output += "List of fish:\n";

        for (Fish fish : this.tankManager.getFish()) {
            output += fish.toString() + "\n";
        }

        return output;
    }
}