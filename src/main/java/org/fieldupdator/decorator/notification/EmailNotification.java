package org.fieldupdator.decorator.notification;

public class EmailNotification extends NotificationDecorator {
    public EmailNotification(Notification notification) {
        super(notification);
    }

    public void send(String message) {
        super.send(message);
        System.out.println(message+" Email");
    }
}
