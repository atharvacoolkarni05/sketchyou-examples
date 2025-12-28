package com.sketchyou.strategy_pattern.strategy;

import org.springframework.stereotype.Service;

@Service("walking") // The Bean name is "walking"
public class WalkingStrategy implements RouteStrategy {
    @Override
    public String buildRoute(String start, String end) {
        return "Calculating fastest walking path...";
    }
}