package prova.ex4;

public class ValidacaoSuspeito extends Validacao {
    private static final Double LIMITE_SUSPEITO = 10000.0;
    @Override
    public boolean validar(Transacao transacao) {
        if (transacao.valor <= LIMITE_SUSPEITO) {
            System.out.println("Validação de valor suspeito aprovada.");
            if (proximaValidacao != null) {
                return proximaValidacao.validar(transacao);
            }
            return true;
        }
        System.out.println("Validação de valor suspeito falhou.");
        return false;
    }
}
