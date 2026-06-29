package ec.edu.espoch.calculadora4.model.object;

public class Calculadora {
 
    private double numeroUno;
    private double numeroDos;
 
    public Calculadora(double numeroUno, double numeroDos) {
        this.numeroUno = numeroUno;
        this.numeroDos = numeroDos;
    }
 
    public Calculadora() {
        this.numeroUno = 0;
        this.numeroDos = 0;
    }
 
    public double getNumeroUno() { 
        return numeroUno; 
    }
    
    public void setNumeroUno(double numeroUno) { 
        this.numeroUno = numeroUno; 
    }
 
    public double getNumeroDos() { 
        return numeroDos; 
    }
    
    public void setNumeroDos(double numeroDos) {
        this.numeroDos = numeroDos; 
    }
 
    public double sumar() { 
        return numeroUno + numeroDos; 
    }
    
    public double restar() { 
        return numeroUno - numeroDos; 
    }
    
    public double multiplicar() { 
        return numeroUno * numeroDos; 
    }
    
    public double dividir() { 
        return numeroUno / numeroDos; 
    }
}


 



















    

