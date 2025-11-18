package prova.ex1;

public class Main {
    public static void main(String[] args) {
        Relatorio relatorioGerencial = RelatorioFactory.criarRelatorio("GERENCIAL", "Dados financeiros do trimestre.");
        Relatorio relatorioEmergencial = RelatorioFactory.criarRelatorio("EMERGENCIAL", "Alerta de segurança!");

        System.out.println("----- Relatórios -----");
        System.out.println("-----> Relatório 1");
        System.out.println(relatorioGerencial.getRelatorio());

        System.out.println("\n-----> Relatório 2");
        System.out.println(relatorioEmergencial.getRelatorio());
    }
}
