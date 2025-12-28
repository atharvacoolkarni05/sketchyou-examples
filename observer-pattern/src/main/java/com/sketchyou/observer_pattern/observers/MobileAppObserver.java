package com.sketchyou.observer_pattern.observers;

import com.sketchyou.observer_pattern.subject.Subject;

public class MobileAppObserver implements Observer<Float> {
    private final String name;

    public MobileAppObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(Subject<Float> subject) {
        // Pulling the data from the subject
        Float currentPrice = subject.getData();
        System.out.println("[" + name + "] Notification: Bitcoin price is now $" + currentPrice);
    }
}