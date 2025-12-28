package com.sketchyou.decorator_pattern.decorator;

import com.sketchyou.decorator_pattern.records.Pizza;

public class PepperoniTopping extends ToppingDecorator {
    Pizza pizza;

    public PepperoniTopping(Pizza pizza) {
        this.pizza = pizza;
    }

    public String getDescription() {
        return pizza.getDescription() + ", Pepperoni";
    }

    public double cost() {
        // base + other toppings + 2.00
        return pizza.cost() + 2.00;
    }
}