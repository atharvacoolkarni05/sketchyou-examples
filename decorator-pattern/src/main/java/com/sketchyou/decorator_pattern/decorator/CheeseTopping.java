package com.sketchyou.decorator_pattern.decorator;

import com.sketchyou.decorator_pattern.records.Pizza;

public class CheeseTopping extends ToppingDecorator {

    Pizza pizza;

    public CheeseTopping(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + "+ Cheese";
    }

    @Override
    public double cost() {
        // 7.99 + 1.50
        return pizza.cost() + 1.50;
    }
}
