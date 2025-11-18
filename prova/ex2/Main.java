package prova.ex2;

public class Main {
    public static void main(String[] args) {
        AnalisadorRisco analisador = new AnalisadorRisco();

        double saldo = 50000.0;
        int idade = 35;
        int anosExperiencia = 10;

        System.out.println("----- Análise de Perfil de Risco -----");
        System.out.println("Saldo: R$ " + saldo);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Experiência: " + anosExperiencia + " anos\n");

        analisador.setEstrategia(new ModeloAgressivo());
        System.out.println("Modelo Agressivo: " + analisador.analisar(saldo, idade, anosExperiencia));

        analisador.setEstrategia(new ModeloModerado());
        System.out.println("Modelo Moderado: " + analisador.analisar(saldo, idade, anosExperiencia));

        analisador.setEstrategia(new ModeloConservador());
        System.out.println("Modelo Conservador: " + analisador.analisar(saldo, idade, anosExperiencia));
    }
}
