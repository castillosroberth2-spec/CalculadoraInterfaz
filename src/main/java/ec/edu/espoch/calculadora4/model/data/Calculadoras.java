package ec.edu.espoch.calculadora4.model.data;
 
import ec.edu.espoch.calculadora4.model.access.InterCalculadora;
import ec.edu.espoch.calculadora4.model.object.Calculadora;
 
public class Calculadoras implements InterCalculadora {
 
    public double sumar(Calculadora calculadora) {
        return calculadora.getNumeroUno() + calculadora.getNumeroDos();
    }
 
    public double restar(Calculadora calculadora) {
        return calculadora.getNumeroUno() - calculadora.getNumeroDos();
    }
 
    public double multiplicar(Calculadora calculadora) {
        return calculadora.getNumeroUno() * calculadora.getNumeroDos();
    }
 
    public double dividir(Calculadora calculadora) {
        return calculadora.getNumeroUno() / calculadora.getNumeroDos();
    }
}
 



















