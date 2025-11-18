package prova.ex1;

public class RelatorioGerencial extends Relatorio {
    public RelatorioGerencial(String content) {
        this.content = content;
    }
    
    public String getRelatorio() {
        return "Relatório Gerencial: \n" + content;
    }
}
