package prova.ex1;

public class RelatorioEmergencial extends Relatorio {
    public RelatorioEmergencial(String content) {
        this.content = content;
    }
    
    public String getRelatorio() {
        return "RELATORIO EMERGENCIAL!!: \n" + content;
    }
}
