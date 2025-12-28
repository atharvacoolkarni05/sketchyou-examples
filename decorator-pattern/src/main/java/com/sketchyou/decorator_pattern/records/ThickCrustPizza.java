package com.sketchyou.decorator_pattern.records;

public class ThickCrustPizza extends Pizza {

    public ThickCrustPizza() {
        description = "Thick Crust Pizza";
    }

    public double cost() {
        return 7.99;
    }
}
