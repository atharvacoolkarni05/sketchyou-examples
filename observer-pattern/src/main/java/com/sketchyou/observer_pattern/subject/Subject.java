package com.sketchyou.observer_pattern.subject;

import com.sketchyou.observer_pattern.observers.Observer;

// The generic type <T> defines what kind of data the Subject holds
public interface Subject<T> {

    // Allow an observer to subscribe
    void registerObserver(Observer<T> o);

    // Allow an observer to unsubscribe
    void removeObserver(Observer<T> o);

    // The "magic" method that updates everyone
    void notifyObservers();

    // Returns the data of type T
    T getData();
}