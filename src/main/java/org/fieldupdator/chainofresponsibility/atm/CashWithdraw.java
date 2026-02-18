package org.fieldupdator.chainofresponsibility.atm;

public abstract class CashWithdraw {
    protected CashWithdraw nextWithdrawn;

    public void setNextWithdrawn(CashWithdraw nextWithdrawn) {
        this.nextWithdrawn = nextWithdrawn;
    }

    public abstract void withdraw(int amount);
}
