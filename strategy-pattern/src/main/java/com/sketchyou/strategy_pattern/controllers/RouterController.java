package com.sketchyou.strategy_pattern.controllers;

import com.sketchyou.strategy_pattern.service.RouterServiceImpl;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/get/route")
public class RouterController {

    private final RouterServiceImpl routerService;

    // 1. Constructor Injection (Preferred over @Autowired)
    public RouterController(RouterServiceImpl routerService) {
        this.routerService = routerService;
    }

    // 2. Accept parameters as Query Strings
    // URL example: GET /get/route/calculate?start=Home&end=Work&mode=car
    @GetMapping("/calculate")
    public String getRoute(@RequestParam String start,
                           @RequestParam String end,
                           @RequestParam String mode) {

        // 3. Delegate to service
        return routerService.calculateRoute(start, end, mode);
    }

}