package org.fieldupdator.decorator.notification;

public class SMSNotification extends NotificationDecorator {
    public SMSNotification(Notification notification) {
        super(notification);
    }

    public void send(String message) {
        System.out.println(message + " SMS");
    }
}
