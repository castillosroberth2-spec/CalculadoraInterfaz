package ec.edu.espoch.calculadora4.controller.model;

import ec.edu.espoch.calculadora4.controller.interfaces.InterfasCalculadoraController;
import ec.edu.espoch.calculadora4.model.access.InterCalculadora;
import ec.edu.espoch.calculadora4.model.data.Calculadoras;
import ec.edu.espoch.calculadora4.model.object.Calculadora;
 
public class ControlesCalculadora {
 
    private Calculadora calculadora;
    private InterfasCalculadoraController view;
    private InterCalculadora metodos;
 
    public ControlesCalculadora(InterfasCalculadoraController view) {
        this.calculadora = new Calculadora();
        this.metodos = new Calculadoras();
        this.view = view;
    }
 
    public void sumar(double n1, double n2) {
        calculadora.setNumeroUno(n1);
        calculadora.setNumeroDos(n2);
        view.mostrar(metodos.sumar(calculadora));
    }
 
    public void restar(double n1, double n2) {
        calculadora.setNumeroUno(n1);
        calculadora.setNumeroDos(n2);
        view.mostrar(metodos.restar(calculadora));
    }
 
    public void multiplicar(double n1, double n2) {
        calculadora.setNumeroUno(n1);
        calculadora.setNumeroDos(n2);
        view.mostrar(metodos.multiplicar(calculadora));
    }
 
    public void dividir(double n1, double n2) {
        if (n2 == 0) {
            view.mostrarerror();
            return;
        }
        calculadora.setNumeroUno(n1);
        calculadora.setNumeroDos(n2);
        view.mostrar(metodos.dividir(calculadora));
    }
}
 


















