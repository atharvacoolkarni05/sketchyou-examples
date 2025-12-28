package com.sketchyou.observer_pattern.service;

import com.sketchyou.observer_pattern.observers.MobileAppObserver;
import com.sketchyou.observer_pattern.subject.BitcoinTracker;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

@Service
public class BitcoinDemoService {

    private final BitcoinTracker btcTracker;

    // Spring automatically injects the tracker here
    public BitcoinDemoService(BitcoinTracker btcTracker) {
        this.btcTracker = btcTracker;
    }

    @PostConstruct
    public void runDemo() {
        System.out.println("--- Starting Bitcoin Observer Demo ---");

        // 1. Create observers
        MobileAppObserver iosApp = new MobileAppObserver("iPhone App");
        MobileAppObserver androidApp = new MobileAppObserver("Android App");

        // 2. Register them
        btcTracker.registerObserver(iosApp);
        btcTracker.registerObserver(androidApp);

        // 3. Simulate a price change
        // This will trigger the 'update' method in both observers
        btcTracker.setPrice(64250.75f);

        System.out.println("--- Demo Initialization Complete ---");
    }
}