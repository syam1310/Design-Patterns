package org.fieldupdator.chainofresponsibility.atm;

public class TwoHundredWithdraw extends CashWithdraw {
    @Override
    public void withdraw(int amount) {
        if (amount >= 200) {
            int notes = amount / 200;
            int remainder = amount % 200;
            System.out.println("Withdrawn " + notes + " notes of 200");
            if (remainder != 0 && nextWithdrawn != null) {
                nextWithdrawn.withdraw(remainder);
            }
        } else if (nextWithdrawn != null) {
            nextWithdrawn.withdraw(amount);
        }
    }
}
