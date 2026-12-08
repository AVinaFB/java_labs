package ru.bmstu.threads;


public class Waiter extends Thread {
    private final Kitchen kitchen;
    private final Order order;

    public Waiter(String name, Kitchen kitchen, Order order) {
        super(name);
        this.kitchen = kitchen;
        this.order = order;
    }

    @Override
    public void run() {
        try {
            System.out.println(getName() + " принял заказ №" + order.getNumber());
            kitchen.addOrder(order);
            order.waitUntilReady();
            System.out.println(getName() + " отдал клиенту заказ №" + order.getNumber());
        } catch (InterruptedException e) {
            interrupt();
        }
    }
}
