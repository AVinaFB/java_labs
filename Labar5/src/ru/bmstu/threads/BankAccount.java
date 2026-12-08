package ru.bmstu.threads;


public class BankAccount {
    private final String name;
    private int balance;

    public BankAccount(String name, int balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }
        this.name = name;
        this.balance = balance;
    }

    // Один общий замок для всех счетов, чтобы перевод был атомарным.
    public static synchronized boolean transfer(BankAccount from, BankAccount to, int amount) {
        if (from == to || amount <= 0 || from.balance < amount || to.balance > Integer.MAX_VALUE - amount) {
            return false;
        }
        from.balance -= amount;
        to.balance += amount;
        return true;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        synchronized (BankAccount.class) {
            return balance;
        }
    }
}
