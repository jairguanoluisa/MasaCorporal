module ec.edu.espoch.imc {
    requires javafx.controls;
    requires javafx.fxml;

    opens ec.edu.espoch.imc.controller.interfaces to javafx.fxml;
    exports ec.edu.espoch.imc;
}
