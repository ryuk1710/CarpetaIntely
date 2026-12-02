module com.example.bellapizza {
    requires javafx.controls;
    requires javafx.fxml;
    requires db4o;
    requires java.desktop;


    opens com.example.bellapizza to javafx.fxml;
    exports com.example.bellapizza;
}