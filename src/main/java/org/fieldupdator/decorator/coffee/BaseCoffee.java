package org.fieldupdator.decorator.coffee;

public class BaseCoffee implements Coffee{
    @Override
    public String getDescription() {
        return "Base Coffee";
    }

    @Override
    public double cost() {
        return 10.0;
    }
}
