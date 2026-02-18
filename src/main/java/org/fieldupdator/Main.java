package org.fieldupdator;

import org.fieldupdator.chainofresponsibility.atm.ATM;
import org.fieldupdator.chainofresponsibility.logging.DebugLogProcessor;
import org.fieldupdator.chainofresponsibility.logging.ErrorLogProcessor;
import org.fieldupdator.chainofresponsibility.logging.InfoLogProcessor;
import org.fieldupdator.chainofresponsibility.logging.LogProcessor;
import org.fieldupdator.decorator.notification.BaseNotification;
import org.fieldupdator.decorator.notification.EmailNotification;
import org.fieldupdator.decorator.notification.Notification;
import org.fieldupdator.decorator.notification.SMSNotification;

public class Main {
    public static void main(String[] args) {
        LogProcessor logProcessor = new InfoLogProcessor(new DebugLogProcessor(new ErrorLogProcessor(null)));
//        logProcessor.log(LogProcessor.DEBUG, "Need to debug");
//        logProcessor.log(LogProcessor.INFO, "Need INFO");
//        logProcessor.log(LogProcessor.ERROR, "Error occurred");

        ATM atm
                 = new ATM();
        atm.withdraw(3700);

        // Strategy
        /*PaymentContext paymentContext = new PaymentContext(new PayPal());
        paymentContext.pay(10);
        CalculationContext calculationContext = new CalculationContext(new Multiplication());
        System.out.println(calculationContext.calculate(1 ,2));*/

        //Observer Design Pattern
       /* StockObservable stockObservable = new IphoneObservableImpl();
        NotificationAlertObserver observer1 = new EmailNotification("xzy@gmail.com", stockObservable);
        NotificationAlertObserver observer2 = new EmailNotification("xyd@gmail.com", stockObservable);
        stockObservable.add(observer1);
        stockObservable.add(observer2);
        stockObservable.setStockCount(10);*/

        /*Coffee coffee
                = new MilkDecorator(new SugarDecorator(new BaseCoffee()));
        System.out.println(coffee.cost());
        System.out.println(coffee.getDescription());*/

        /*Notification notification
                = new SMSNotification(new EmailNotification(new BaseNotification()));
        notification.send("Notification sent via: ");*/

    }
}