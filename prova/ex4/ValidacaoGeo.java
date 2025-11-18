package prova.ex4;

public class ValidacaoGeo extends Validacao {
    public boolean validar(Transacao transacao) {
        if (transacao.localizacao.equals("País Permitido")) {
            System.out.println("Validação geográfica aprovada.");
            if (proximaValidacao != null) {
                return proximaValidacao.validar(transacao);
            }
            return true;
        }
        System.out.println("Validação geográfica falhou.");
        return false;
    }
}
