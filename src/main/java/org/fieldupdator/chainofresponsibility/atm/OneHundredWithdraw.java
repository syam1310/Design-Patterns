package org.fieldupdator.chainofresponsibility.atm;

public class OneHundredWithdraw extends CashWithdraw {
    @Override
    public void withdraw(int amount) {
        if (amount >= 100) {
            int notes = amount / 100;
            int remainder = amount % 100;
            System.out.println("Withdrawn " + notes + " notes of 100");
            if (remainder != 0 && nextWithdrawn != null) {
                nextWithdrawn.withdraw(remainder);
            }
        } else if (nextWithdrawn != null) {
            nextWithdrawn.withdraw(amount);
        }
    }
}
