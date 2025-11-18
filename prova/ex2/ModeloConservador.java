package prova.ex2;

public class ModeloConservador implements EstrategiaRisco {
    public double calcularRisco(double saldo, int idade, int anosExperiencia) {
        return (saldo * 0.03) + (idade * 0.1) + (anosExperiencia * 0.5);
    }
}
