package org.fieldupdator.strategy;

public class CalculationContext {
    private CalculationStrategy calculationStrategy;

    public CalculationContext(CalculationStrategy calculationStrategy){
        this.calculationStrategy = calculationStrategy;
    }

    public int calculate(int a, int b){
        return calculationStrategy.calculate(a, b);
    }
}
