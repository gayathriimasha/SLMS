package patterns.observer;

import java.util.ArrayList;
import java.util.List;

public class NotificationManager {
    
    private List<Observer> observers;
    
    public NotificationManager() {
        this.observers = new ArrayList<>();
    }
    
    // Register an observer
    public void registerObserver(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            System.out.println("✓ Observer registered: " + observer.getObserverId());
        }
    }
    
    // Unregister an observer
    public void unregisterObserver(Observer observer) {
        observers.remove(observer);
        System.out.println("✓ Observer unregistered: " + observer.getObserverId());
    }
    
    // Notify all observers
    public void notifyAllObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
    
    // Notify specific observer by ID
    public void notifyObserver(String observerId, String message) {
        for (Observer observer : observers) {
            if (observer.getObserverId().equals(observerId)) {
                observer.update(message);
                return;
            }
        }
        System.out.println("✗ Observer not found: " + observerId);
    }
    
    // Get all registered observers
    public List<Observer> getObservers() {
        return observers;
    }
    
    // Get observer count
    public int getObserverCount() {
        return observers.size();
    }
}
