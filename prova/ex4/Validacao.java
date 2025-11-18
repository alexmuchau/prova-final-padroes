package prova.ex4;

public abstract class Validacao {
    public Validacao proximaValidacao;
    public abstract boolean validar(Transacao transacao);
}
