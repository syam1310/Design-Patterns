package org.fieldupdator.decorator.notification;

public class BaseNotification implements Notification{
    @Override
    public void send(String message) {
        System.out.println("Base Notification: "+ message);
    }
}
