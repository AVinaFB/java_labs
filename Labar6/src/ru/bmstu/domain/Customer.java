package ru.bmstu.domain;

import java.util.List;

public class Customer {
    private String email;
    private List<Purchase> purchases;

    public Customer(String email, List<Purchase> purchases) {
        this.email = email;
        this.purchases = purchases;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Purchase> getPurchases() { return purchases; }
    public void setPurchases(List<Purchase> purchases) { this.purchases = purchases; }

}
