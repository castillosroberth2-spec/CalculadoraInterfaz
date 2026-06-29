module ec.edu.espoch.calculadora4fxml {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens ec.edu.espoch.calculadora4 to javafx.fxml;
    exports ec.edu.espoch.calculadora4;
    opens ec.edu.espoch.calculadora4.controller.interfaces to javafx.fxml;
    exports ec.edu.espoch.calculadora4.controller.interfaces;
}
