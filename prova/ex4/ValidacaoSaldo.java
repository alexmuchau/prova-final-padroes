package prova.ex4;

public class ValidacaoSaldo extends Validacao {
    @Override
    public boolean validar(Transacao transacao) {
        if (transacao.saldoRemetente >= transacao.valor) {
            System.out.println("Validação de saldo aprovada.");
            if (proximaValidacao != null) {
                return proximaValidacao.validar(transacao);
            }
            return true;
        }
        System.out.println("Validação de saldo falhou.");
        return false;
    }
}
