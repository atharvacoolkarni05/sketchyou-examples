package com.sketchyou.strategy_pattern.service;

import com.sketchyou.strategy_pattern.strategy.RouteStrategy;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class RouterServiceImpl implements RouterService {

    private final Map<String, RouteStrategy> strategyMap;

    // Spring automatically injects all beans implementing RouteStrategy into this Map
    public RouterServiceImpl(Map<String, RouteStrategy> strategyMap) {
        this.strategyMap = strategyMap;
    }

    @Override
    public String calculateRoute(String start, String end, String mode) {
        // Fetch the strategy from the map using the mode (e.g., "car", "walking")
        RouteStrategy strategy = strategyMap.get(mode);

        if (strategy == null) {
            throw new IllegalArgumentException("Invalid routing mode: " + mode);
        }

        return strategy.buildRoute(start, end);
    }
}