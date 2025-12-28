package com.sketchyou.observer_pattern.subject;

import com.sketchyou.observer_pattern.observers.Observer;

import java.util.ArrayList;
import java.util.List;

public class BitcoinTracker implements Subject<Float> {
    // 1. We need a list to hold all subscribers
    private final List<Observer<Float>> observers = new ArrayList<>();
    private float price;

    public void registerObserver(Observer<Float> o) {
        observers.add(o);
    }

    public void removeObserver(Observer<Float> o) {
        observers.remove(o);
    }

    // 2. The Loop: Go through the list and update everyone
    public void notifyObservers() {
        for (Observer<Float> observer : observers) {
            observer.update(this);
        }
    }

    // 3. The Trigger: When data changes, we notify!
    public void setPrice(float newPrice) {
        this.price = newPrice;
        notifyObservers();
    }

    public Float getData(){
        return price;
    }
}