package prova.ex3;

public class Main {
    public static void main(String[] args) {
        Sensor umidade = new Sensor("Umidade");
        Sensor temperatura = new Sensor("Temperatura");
        
        Observer obs1 = new Observer();
        Observer obs2 = new Observer();
        Observer obs3 = new Observer();
        Observer obs4 = new Observer();
        
        umidade.addObserver(obs1);
        umidade.addObserver(obs2);
        temperatura.addObserver(obs3);
        temperatura.addObserver(obs4);
        
        umidade.newCheck();
        temperatura.newCheck();
    }
}
