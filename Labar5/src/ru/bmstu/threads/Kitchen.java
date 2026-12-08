package ru.bmstu.threads;


import java.util.LinkedList;

public class Kitchen {
    private final LinkedList<Order> orders = new LinkedList<>();
    private final int capacity;
    private boolean closed;

    public Kitchen(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void addOrder(Order order) throws InterruptedException {
        while (orders.size() >= capacity && !closed) {
            wait();
        }
        if (closed) {
            throw new IllegalStateException("Кухня закрыта");
        }
        orders.addLast(order);
        notifyAll();
    }

    public synchronized Order takeOrder() throws InterruptedException {
        while (orders.isEmpty() && !closed) {
            wait();
        }
        if (orders.isEmpty()) {
            return null; // Кухня закрыта, заказов больше нет.
        }
        Order order = orders.removeFirst();
        notifyAll();
        return order;
    }

    public synchronized void close() {
        closed = true;
        notifyAll();
    }
}
