package ru.bmstu.threads;


public class Chef extends Thread {
    private final Kitchen kitchen;

    public Chef(String name, Kitchen kitchen) {
        super(name);
        this.kitchen = kitchen;
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted()) {
                Order order = kitchen.takeOrder();
                if (order == null) {
                    break;
                }

                // Один повар готовит один заказ, по одному блюду за раз.
                // Приготовление идёт вне synchronized, повара не мешают друг другу.
                for (Dish dish : order.getDishes()) {
                    System.out.println(getName() + " готовит " + dish.getName()
                            + " (заказ №" + order.getNumber() + ")");
                    Thread.sleep(dish.getCookingTime());
                }
                order.markReady();
            }
        } catch (InterruptedException e) {
            interrupt();
        }
    }
}
