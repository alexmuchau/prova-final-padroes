package prova.ex4;

public class Transacao {
    public Double valor;
    public Double saldoRemetente;
    public String localizacao;
    
    public Transacao(Double valor, Double saldoRemetente, String localizacao) {
        this.valor = valor;
        this.saldoRemetente = saldoRemetente;
        this.localizacao = localizacao;
    }
}
