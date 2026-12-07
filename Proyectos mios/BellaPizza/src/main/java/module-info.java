module com.example.bellapizza {
    requires javafx.controls;
    requires javafx.fxml;
    requires db4o;
    requires java.desktop;
    requires java.sql;


    opens com.example.bellapizza.consul to javafx.base;
    opens com.example.bellapizza to javafx.fxml;
    opens com.example.bellapizza.cli to javafx.fxml;
    opens com.example.bellapizza.propi to javafx.fxml;
    opens com.example.bellapizza.usuarios to javafx.base;
    exports com.example.bellapizza;
}