package prova.ex2;

public class AnalisadorRisco {
    private EstrategiaRisco estrategia;

    public void setEstrategia(EstrategiaRisco estrategia) {
        this.estrategia = estrategia;
    }

    public double analisar(double saldo, int idade, int anosExperiencia) {
        return estrategia.calcularRisco(saldo, idade, anosExperiencia);
    }
}
