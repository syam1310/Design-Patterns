package org.fieldupdator.observable;

import org.fieldupdator.observable.observer.NotificationAlertObserver;

import java.util.ArrayList;
import java.util.List;

public class IphoneObservableImpl implements StockObservable {
    List<NotificationAlertObserver> notificationAlertObservers = new ArrayList<>();
    int stockCount = 0;



    @Override
    public void add(NotificationAlertObserver notificationAlertObserver) {
        notificationAlertObservers.add(notificationAlertObserver);
    }

    @Override
    public void remove(NotificationAlertObserver notificationAlertObserver) {
        notificationAlertObservers.remove(notificationAlertObserver);
    }

    @Override
    public void setStockCount(int newStockAdded) {
        if (stockCount == 0) {
            notifySubscriber();
        }
        stockCount = stockCount + newStockAdded;
    }

    public int getStockCount(){
        return stockCount;
    }

    @Override
    public void notifySubscriber() {
        /*notificationAlertObservers.stream().forEach(NotificationAlertObserver::update);*/
        notificationAlertObservers.forEach(NotificationAlertObserver::update);
    }
}
