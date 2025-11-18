package prova.ex2;

public class ModeloModerado implements EstrategiaRisco {
    public double calcularRisco(double saldo, int idade, int anosExperiencia) {
        return (saldo * 0.08) + (idade * 0.3) + (anosExperiencia * 1.0);
    }
}
