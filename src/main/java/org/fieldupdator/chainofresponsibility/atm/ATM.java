package org.fieldupdator.chainofresponsibility.atm;

import java.util.List;

public class ATM {
    private CashWithdraw cashWithdraw;

    public ATM() {
        /*CashWithdraw w2000 = new TwoThousandWithdraw();
        CashWithdraw w500 = new FiveHundredWithdraw();
        CashWithdraw w200 = new TwoHundredWithdraw();
        CashWithdraw w100 = new OneHundredWithdraw();

        w2000.setNextWithdrawn(w500);
        w500.setNextWithdrawn(w200);
        w200.setNextWithdrawn(w100);

        cashWithdraw = w2000;*/

        List<CashWithdraw> handlers = List.of(
                new TwoThousandWithdraw(),
                new FiveHundredWithdraw(),
                new TwoHundredWithdraw(),
                new OneHundredWithdraw()
        );

        for (int i = 0; i < handlers.size() - 1; i++) {
            handlers.get(i).setNextWithdrawn(handlers.get(i + 1));
        }

        cashWithdraw = handlers.get(0);
    }

    public void withdraw(int amount) {
        if (amount % 100 != 0) {
            System.out.println("Amount must be multiple of 100");
            return;
        } else {
            cashWithdraw.withdraw(amount);
        }
    }
}
