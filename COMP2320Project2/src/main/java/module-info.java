module edu.westga.comp2320.fishtank {
    requires javafx.controls;
    requires javafx.fxml;

    opens edu.westga.comp2320.fishtank to javafx.fxml;
    exports edu.westga.comp2320.fishtank;
}