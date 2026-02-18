package org.fieldupdator.strategy;

/*The Strategy Pattern solves the problem of having multiple conditional statements (if-else or switch cases) for selecting different behaviors.

Instead of hardcoding logic inside a class, you:

Extract each algorithm into a separate class.

Use a common interface.

Inject the desired behavior at runtime.

You use it when:

You have multiple ways to perform a task.

You want to avoid long if-else chains.

You want to follow Open/Closed Principle (open for extension, closed for modification).

You want runtime flexibility.*/

public interface PaymentStrategy {
    void pay(int amount);
}
