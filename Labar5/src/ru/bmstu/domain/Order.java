package ru.bmstu.domain;

import java.time.LocalDate;
import java.util.List;

public class Order {
    private int orderId;
    private String customer;
    private List<Item> items;
    private LocalDate orderDate;

    public Order(int orderId, String customer, List<Item> items, LocalDate orderDate) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = items;
        this.orderDate = orderDate;
    }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    public String getCustomer() { return customer; }
    public void setCustomer(String customer) { this.customer = customer; }
    public List<Item> getItems() { return items; }
    public void setItems(List<Item> items) { this.items = items; }
    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }

    public double getTotal() {
        return items.stream().mapToDouble(Item::getPrice).sum();
    }

    @Override
    public String toString() {
        return "Заказ №" + orderId + ", дата: " + orderDate + ", сумма: " + getTotal();
    }

}
