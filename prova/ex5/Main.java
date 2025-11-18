package prova.ex5;

public class Main {
    public static void main(String[] args) {
        LogManager logger1 = LogManager.getInstance();
        LogManager logger2 = LogManager.getInstance();

        logger1.logError("Falha na conexão com banco de dados");
        logger2.logEvent("Usuario autenticado com sucesso");
        logger1.logAudit("Acesso ao módulo financeiro");

        System.out.println("\nVerificação de instância única:");
        System.out.println("logger1 == logger2: " + (logger1 == logger2));
    }
}
