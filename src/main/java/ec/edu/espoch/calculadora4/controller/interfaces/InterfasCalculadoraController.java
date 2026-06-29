package ec.edu.espoch.calculadora4.controller.interfaces;

import ec.edu.espoch.calculadora4.controller.model.ControlesCalculadora;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
 
public class InterfasCalculadoraController implements Initializable {
 
    @FXML private TextField txtNumero1;
    @FXML private TextField txtNumero2;
    @FXML private Label lblResultado;
 
    private ControlesCalculadora controlesCalculadora;
 
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        controlesCalculadora = new ControlesCalculadora(this);
    }
 
    @FXML
    private void handleSumar() {
        try {
            double n1 = Double.parseDouble(txtNumero1.getText().trim());
            double n2 = Double.parseDouble(txtNumero2.getText().trim());
            controlesCalculadora.sumar(n1, n2);
        } catch (NumberFormatException e) {
            mostrarerror();
        }
    }
 
    @FXML
    private void handleRestar() {
        try {
            double n1 = Double.parseDouble(txtNumero1.getText().trim());
            double n2 = Double.parseDouble(txtNumero2.getText().trim());
            controlesCalculadora.restar(n1, n2);
        } catch (NumberFormatException e) {
            mostrarerror();
        }
    }
 
    @FXML
    private void handleMultiplicar() {
        try {
            double n1 = Double.parseDouble(txtNumero1.getText().trim());
            double n2 = Double.parseDouble(txtNumero2.getText().trim());
            controlesCalculadora.multiplicar(n1, n2);
        } catch (NumberFormatException e) {
            mostrarerror();
        }
    }
 
    @FXML
    private void handleDividir() {
        try {
            double n1 = Double.parseDouble(txtNumero1.getText().trim());
            double n2 = Double.parseDouble(txtNumero2.getText().trim());
            controlesCalculadora.dividir(n1, n2);
        } catch (NumberFormatException e) {
            mostrarerror();
        }
    }
 
    public void mostrar(double resultado) {
        lblResultado.setText(String.valueOf(resultado));
    }
 
    public void mostrarerror() {
        lblResultado.setText("Error: ingresa números válidos");
    }
}