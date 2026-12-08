package ru.bmstu.threads;


import java.util.ArrayList;
import java.util.Random;

public class Client extends Thread {
    private final BankAccount[] accounts;
    private final Random random = new Random();
    private final ArrayList<Long> transferTimes = new ArrayList<>();

    public Client(String name, BankAccount[] accounts) {
        super(name);
        if (accounts.length < 2) {
            throw new IllegalArgumentException("Нужно хотя бы два счета");
        }
        this.accounts = accounts;
    }

    @Override
    public void run() {
        // Разрешаем не больше пяти успешных переводов за секунду.
        // После пятого перевода за эту секунду клиент прекращает работу.
        try {
            for (int i = 0; i < 15 && !isInterrupted(); i++) {
                int from = random.nextInt(accounts.length);
                int to = random.nextInt(accounts.length);
                while (from == to) {
                    to = random.nextInt(accounts.length);
                }

                int amount = random.nextInt(100) + 1;
                if (BankAccount.transfer(accounts[from], accounts[to], amount)) {
                    System.out.println(getName() + ": " + accounts[from].getName()
                            + " -> " + accounts[to].getName() + ", сумма " + amount);
                    long now = System.currentTimeMillis();
                    while (!transferTimes.isEmpty() && now - transferTimes.get(0) >= 1000) {
                        transferTimes.remove(0);
                    }
                    transferTimes.add(now);
                    if (transferTimes.size() >= 5) {
                        System.out.println(getName() + ": достигнут лимит переводов, прерывание");
                        interrupt();
                    }
                } else {
                    System.out.println(getName() + ": недостаточно средств");
                }
                Thread.sleep(50);
            }
        } catch (InterruptedException e) {
            // sleep выбросил исключение после interrupt().
            interrupt();
        }
        System.out.println(getName() + " завершил работу");
    }
}
