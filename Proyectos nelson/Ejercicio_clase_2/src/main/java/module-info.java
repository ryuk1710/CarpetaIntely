module com.example.ejercicio_clase_2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.ejercicio_clase_2 to javafx.fxml;
    exports com.example.ejercicio_clase_2;
}