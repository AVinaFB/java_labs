package ru.bmstu.threads;


import java.util.List;
import java.util.Random;

public class ThreadDemo {
    public static void demo() throws InterruptedException {
        System.out.println("Задание 1. Максимум массива");
        int[] numbers = new int[100000];
        Random random = new Random();
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(100000);
        }
        numbers[54321] = 100000;
        System.out.println("Максимум: " + findMax(numbers));

        System.out.println("\nЗадание 2. Банк");
        bankDemo();

        System.out.println("\nЗадание 3. Ресторан");
        restaurantDemo();
    }

    public static int findMax(int[] numbers) throws InterruptedException {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Массив пуст");
        }
        int count = Math.min(4, numbers.length);
        MaxThread[] threads = new MaxThread[count];
        for (int i = 0; i < count; i++) {
            int start = i * numbers.length / count;
            int end = (i + 1) * numbers.length / count;
            threads[i] = new MaxThread(numbers, start, end);
            threads[i].start();
        }
        int max = Integer.MIN_VALUE;
        for (MaxThread thread : threads) {
            thread.join();
            if (thread.getMax() > max) {
                max = thread.getMax();
            }
        }
        return max;
    }

    public static void bankDemo() throws InterruptedException {
        BankAccount[] accounts = {
                new BankAccount("Счет 1", 1000),
                new BankAccount("Счет 2", 1000),
                new BankAccount("Счет 3", 1000)
        };
        Client[] clients = {
                new Client("Клиент 1", accounts),
                new Client("Клиент 2", accounts),
                new Client("Клиент 3", accounts)
        };
        System.out.println("Начальная общая сумма: 3000");
        for (Client client : clients) {
            client.start();
        }
        for (Client client : clients) {
            client.join();
        }

        int total = 0;
        for (BankAccount account : accounts) {
            System.out.println(account.getName() + ": " + account.getBalance());
            total += account.getBalance();
        }
        System.out.println("Итоговая общая сумма: " + total);
    }

    public static void restaurantDemo() throws InterruptedException {
        Kitchen kitchen = new Kitchen(2); // Не больше двух ожидающих заказов.
        Chef chef1 = new Chef("Повар 1", kitchen);
        Chef chef2 = new Chef("Повар 2", kitchen);

        Waiter[] waiters = {
                new Waiter("Официант 1", kitchen, new Order(1,
                        List.of(new Dish("суп", 200), new Dish("салат", 150)))),
                new Waiter("Официант 2", kitchen, new Order(2,
                        List.of(new Dish("пицца", 300)))),
                new Waiter("Официант 3", kitchen, new Order(3,
                        List.of(new Dish("паста", 250)))),
                new Waiter("Официант 4", kitchen, new Order(4,
                        List.of(new Dish("рыба", 200)))),
                new Waiter("Официант 5", kitchen, new Order(5,
                        List.of(new Dish("чай", 100))))
        };

        chef1.start();
        chef2.start();
        for (Waiter waiter : waiters) {
            waiter.start();
        }
        for (Waiter waiter : waiters) {
            waiter.join();
        }
        kitchen.close();
        chef1.join();
        chef2.join();
        System.out.println("Все заказы выполнены");
    }
}
