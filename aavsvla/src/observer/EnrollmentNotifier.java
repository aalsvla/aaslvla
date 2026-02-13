package observer;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentNotifier {
    private List<Observer> observers;

    public EnrollmentNotifier() {
        this.observers = new ArrayList<>();
    }

    public void attach(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void detach(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }

    public void notifySpecificObserver(Observer observer, String message) {
        if (observers.contains(observer)) {
            observer.update(message);
        }
    }
}