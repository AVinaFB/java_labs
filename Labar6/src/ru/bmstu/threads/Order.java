package ru.bmstu.threads;


import java.util.List;

public class Order {
    private final int number;
    private final List<Dish> dishes;
    private boolean ready;

    public Order(int number, List<Dish> dishes) {
        this.number = number;
        this.dishes = dishes;
    }

    public int getNumber() {
        return number;
    }

    public List<Dish> getDishes() {
        return dishes;
    }

    public synchronized void waitUntilReady() throws InterruptedException {
        while (!ready) {
            wait();
        }
    }

    public synchronized void markReady() {
        ready = true;
        notifyAll();
    }
}
