package ru.bmstu.service;

import ru.bmstu.domain.*;
import java.time.LocalDate;
import java.util.List;

public class StreamDemo {
    public static void demo() throws InvalidPhoneNumberException {
        LocalDate today = LocalDate.now();

        System.out.println("Задание 1");
        Student a = new Student("Иван", "Иванов", 23, "89001234567", "ИУК5", 2);
        a.addSubject("Java", 91);
        Student b = new Student("Анна", "Петрова", 22, "89001234568", "ИУК5", 2);
        b.addSubject("Java", 85);
        Student c = new Student("Олег", "Сидоров", 20, "89001234569", "ИУК5", 2);
        c.addSubject("Java", 99);
        Student d = new Student("Мария", "Орлова", 24, "89001234570", "ИУК5", 2);
        d.addSubject("Java", 80);
        System.out.println(StreamTasks.filterStudents(List.of(a, b, c, d)));

        System.out.println("\nЗадание 2");
        List<Employee> employees = List.of(
                new Employee("Иван", 26, "IT", 70000),
                new Employee("Анна", 22, "IT", 60000),
                new Employee("Петр", 24, "IT", 80000),
                new Employee("Олег", 30, "IT", 90000),
                new Employee("Мария", 19, "IT", 50000),
                new Employee("Елена", 20, "HR", 75000));
        System.out.println(StreamTasks.topEmployees(employees));

        System.out.println("\nЗадание 3");
        List<Order> orders = List.of(
                new Order(1, "Иван", List.of(new Item("clothing", 100),
                        new Item("electronics", 200)), today.minusDays(5)),
                new Order(2, "Анна", List.of(new Item("clothing", 150)), today.minusDays(10)),
                new Order(3, "Иван", List.of(new Item("clothing", 50)), today.minusDays(2)),
                new Order(4, "Олег", List.of(new Item("clothing", 900)), today.minusMonths(2)),
                new Order(5, "Анна", List.of(new Item("food", 80)), today.minusDays(1)));
        StreamTasks.printOrders(orders);

        System.out.println("\nЗадание 4");
        List<Product> products = List.of(
                new Product("Клавиатура", 100, 5),
                new Product("Монитор", 200, 2),
                new Product("Мышь", 70, 0),
                new Product("Кабель", 50, 10));
        System.out.println(StreamTasks.availableProducts(products));

        System.out.println("\nЗадание 5");
        Purchase phone = new Purchase("electronics", 1200, today.minusDays(5));
        Customer customer1 = new Customer("ivan@example.com", List.of(phone,
                new Purchase("food", 100, today.minusDays(6))));
        Customer customer2 = new Customer("anna@example.com", List.of(
                new Purchase("clothing", 1100, today.minusDays(20)),
                new Purchase("electronics", 200, today.minusDays(20)),
                new Purchase("food", 50, today.minusDays(2))));
        Customer customer3 = new Customer("oleg@example.com", List.of(
                new Purchase("electronics", 1000, today.minusDays(1))));
        System.out.println(StreamTasks.customerEmails(List.of(customer1, customer2, customer3)));
        System.out.printf("Новая сумма покупки телефона: %.2f%n", phone.getAmount());
    }
}
