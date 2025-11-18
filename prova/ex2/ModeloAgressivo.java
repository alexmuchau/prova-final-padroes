package prova.ex2;

public class ModeloAgressivo implements EstrategiaRisco {
    public double calcularRisco(double saldo, int idade, int anosExperiencia) {
        return (saldo * 0.15) + (idade * 0.5) + (anosExperiencia * 2.0);
    }
}
