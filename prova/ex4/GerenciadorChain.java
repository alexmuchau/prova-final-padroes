package prova.ex4;

public class GerenciadorChain {
    public Validacao primeiraValidacao;
    public Validacao ultimaValidacao;
    
    public void adicionarValidacao(Validacao validacao) {
        if (primeiraValidacao == null) {
            primeiraValidacao = validacao;
            ultimaValidacao = validacao;
        } else {
            ultimaValidacao.proximaValidacao = validacao;
            ultimaValidacao = validacao;
        }
    }
    
    public void validar(Transacao transacao) {
        System.out.println("\nIniciando validação da transação...");
        if (primeiraValidacao != null) {
            boolean resultado = primeiraValidacao.validar(transacao);
            if (resultado) {
                System.out.println("Transação aprovada.");
            } else {
                System.out.println("Transação rejeitada.");
            }
        } else {
            System.out.println("Nenhuma validação configurada.");
        }
    }
}
