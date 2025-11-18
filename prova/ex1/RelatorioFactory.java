package prova.ex1;

public class RelatorioFactory {
    public static Relatorio criarRelatorio(String tipo, String content) {
        if (tipo.equalsIgnoreCase("GERENCIAL")) {
            return new RelatorioGerencial(content);
        } else if (tipo.equalsIgnoreCase("EMERGENCIAL")) {
            return new RelatorioEmergencial(content);
        }
        return null;
    }
}
