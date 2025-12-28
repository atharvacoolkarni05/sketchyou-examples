package com.sketchyou.strategy_pattern.strategy;

import org.springframework.stereotype.Service;

@Service("car") // The Bean name is "car"
public class CarStrategy implements RouteStrategy {
    @Override
    public String buildRoute(String start, String end) {
        return "Building route for roads...";
    }
}