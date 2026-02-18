package org.fieldupdator.strategy;

public class Addition implements CalculationStrategy{
    @Override
    public int calculate(int a, int b) {
        return a + b;
    }
}
