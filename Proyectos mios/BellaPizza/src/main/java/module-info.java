module com.example.bellapizza {
    requires javafx.controls;
    requires javafx.fxml;
    requires db4o;
    requires java.desktop;

    opens com.example.bellapizza to javafx.fxml;
    opens com.example.bellapizza.cli to javafx.fxml;
    opens com.example.bellapizza.propi to javafx.fxml;
    exports com.example.bellapizza;
}