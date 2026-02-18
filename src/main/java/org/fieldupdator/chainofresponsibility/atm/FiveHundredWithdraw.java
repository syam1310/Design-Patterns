package org.fieldupdator.chainofresponsibility.atm;

public class FiveHundredWithdraw extends CashWithdraw {
    @Override
    public void withdraw(int amount) {
        if (amount >= 500) {
            int notes = amount / 500;
            int remainder = amount % 500;
            System.out.println("Withdrawn " + notes + " notes of 500");
            if (remainder != 0 && nextWithdrawn != null) {
                nextWithdrawn.withdraw(remainder);
            }
        } else if (nextWithdrawn != null) {
            nextWithdrawn.withdraw(amount);
        }
    }
}
