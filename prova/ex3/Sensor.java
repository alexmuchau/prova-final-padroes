package prova.ex3;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Sensor {
    List<Observer> observers = new ArrayList<>();
    String tipo;
    
    public Sensor(String tipo) {
        this.tipo = tipo;
    }
    
    public void newCheck() {
        Random random = new Random();
        int randomInt = random.nextInt();
        String data = this.tipo + " | " + randomInt;
        notifyObservers(data);
    }
    
    public void addObserver(Observer observer) {
        observers.add(observer);
    }
    
    public void notifyObservers(String data) {
        for (Observer observer : observers) {
            observer.getNotify(data);
        }
    }
}
