package org.fieldupdator.observable;

import org.fieldupdator.observable.observer.NotificationAlertObserver;

public interface StockObservable {
    void add(NotificationAlertObserver notificationAlertObserver);
    void remove(NotificationAlertObserver notificationAlertObserver);
    void setStockCount(int newStockAdded);
    void notifySubscriber();

}
