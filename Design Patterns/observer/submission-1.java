interface Observer {
    void notify(String itemName);
}

class Customer implements Observer {
    private String name;
    private int notifications;

    public Customer(String name) {
        this.name = name;
        this.notifications = 0;
    }

    public void notify(String itemName) {
        this.notifications += 1;
    }

    public int countNotifications() {
        return this.notifications;
    }
}

class OnlineStoreItem {
    private String itemName;
    private int stock;
    private HashSet<Observer> customers;
    public OnlineStoreItem(String itemName, int stock) {
        this.itemName = itemName;
        this.stock = stock;
        customers = new HashSet<>();
    }

    public void subscribe(Observer observer) {
        customers.add(observer);
    }

    public void unsubscribe(Observer observer) {
        customers.remove(observer);
    }

    public void updateStock(int newStock) {
        boolean backInStock = stock == 0 && newStock > 0;
        stock = newStock;
        if (backInStock) {
            notifyAll(customers);
        }   
    }

    public void notifyAll(HashSet<Observer> observers) {
        for (Observer observer: observers) {
            observer.notify(itemName);
        }
    }
}
