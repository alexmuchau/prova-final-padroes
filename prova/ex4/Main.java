package prova.ex4;

public class Main {
    public static void main(String[] args) {
        Transacao transacaoFalhaSaldo = new Transacao(
            1500.0,
            1000.0,
            "País Permitido"
        );
        
        Transacao transacaoFalhaGeo = new Transacao(
            1000.0,
            2000.0,
            "Zambia"
        );
        
        Transacao transacaoFalhaSuspeito = new Transacao(
            10000000.0,
            2000000000.0,
            "País Permitido"
        );
        
        Transacao transacaoCorreta = new Transacao(
            1500.0,
            3000.0,
            "País Permitido"
        );
        
        GerenciadorChain gerenciador = new GerenciadorChain();
        gerenciador.validar(transacaoFalhaGeo);
        
        gerenciador.adicionarValidacao(new ValidacaoGeo());
        gerenciador.adicionarValidacao(new ValidacaoSaldo());
        gerenciador.adicionarValidacao(new ValidacaoSuspeito());
        
        gerenciador.validar(transacaoFalhaGeo);
        gerenciador.validar(transacaoFalhaSaldo);
        gerenciador.validar(transacaoFalhaSuspeito);
        gerenciador.validar(transacaoCorreta);
    }
}
