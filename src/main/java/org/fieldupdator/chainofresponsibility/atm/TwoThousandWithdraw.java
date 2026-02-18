package org.fieldupdator.chainofresponsibility.atm;

public class TwoThousandWithdraw extends CashWithdraw {
    @Override
    public void withdraw(int amount) {
        if (amount >= 2000) {
            int notes = amount / 2000;
            int remainder = amount % 2000;
            System.out.println("Withdrawn " + notes + " notes of 2000");
            if (remainder != 0 && nextWithdrawn != null) {
                nextWithdrawn.withdraw(remainder);
            }
        } else if (nextWithdrawn != null) {
            nextWithdrawn.withdraw(amount);
        }
    }
}
