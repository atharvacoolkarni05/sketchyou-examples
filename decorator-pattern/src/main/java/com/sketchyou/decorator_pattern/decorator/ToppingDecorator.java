package com.sketchyou.decorator_pattern.decorator;

import com.sketchyou.decorator_pattern.records.Pizza;

public abstract class ToppingDecorator extends Pizza {
    public abstract String getDescription();
}
