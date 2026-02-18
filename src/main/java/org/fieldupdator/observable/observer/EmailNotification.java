package org.fieldupdator.observable.observer;

import org.fieldupdator.observable.IphoneObservableImpl;
import org.fieldupdator.observable.StockObservable;

public class EmailNotification implements NotificationAlertObserver {

    String email;
    StockObservable stockObservable;

    public EmailNotification(String email, StockObservable stockObservable) {
        this.email = email;
        this.stockObservable = stockObservable;
    }

    @Override
    public void update() {
        sendMail(email, "product is in stock hurry up!");
    }

    private void sendMail(String email, String msg) {
        System.out.println("mail sent to: "+ email);
    }
}
