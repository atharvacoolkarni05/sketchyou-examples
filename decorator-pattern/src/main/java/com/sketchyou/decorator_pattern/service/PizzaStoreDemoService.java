package com.sketchyou.decorator_pattern.service;

import com.sketchyou.decorator_pattern.decorator.CheeseTopping;
import com.sketchyou.decorator_pattern.decorator.PepperoniTopping;
import com.sketchyou.decorator_pattern.records.Pizza;
import com.sketchyou.decorator_pattern.records.ThickCrustPizza;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

@Service
public class PizzaStoreDemoService {
    @PostConstruct
    public void runDemo() {

        // 1. Start with the base
        Pizza myPizza = new ThickCrustPizza();
        System.out.println(myPizza.getDescription() + " $" + myPizza.cost());


        // 2. Add Cheese (Wrap the pizza)
        myPizza = new CheeseTopping(myPizza);



        // 3. Add Pepperoni (Wrap it again)
        myPizza = new PepperoniTopping(myPizza);


        // 4. Print the final result
        // Output: "Thick Crust Pizza, Cheese, Pepperoni $11.49"
        System.out.println(myPizza.getDescription() + " $" + myPizza.cost());
    }
}
