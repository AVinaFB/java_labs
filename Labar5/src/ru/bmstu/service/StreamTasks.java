package ru.bmstu.service;

import ru.bmstu.domain.*;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamTasks {
    // 1. Студенты старше 20 лет, у которых есть оценка выше 80.
    public static List<String> filterStudents(List<Student> students) {
        return students.stream()
                .filter(s -> s.getAge() > 20)
                .filter(s -> s.getSubjects().values().stream()
                        .anyMatch(grade -> grade > 80))
                .sorted(Comparator.comparing(Student::getFirstName))
                .map(Student::getFirstName)
                .collect(Collectors.toList());
    }

    // 2. Три самых молодых сотрудника IT с зарплатой выше 50 000.
    public static List<String> topEmployees(List<Employee> employees) {
        return employees.stream()
                .filter(e -> e.getSalary() > 50000)
                .filter(e -> e.getDepartment().equals("IT"))
                .sorted(Comparator.comparingInt(Employee::getAge))
                .limit(3)
                .map(e -> e.getName() + ", " + e.getAge())
                .collect(Collectors.toList());
    }

    // 3. Заказы за последний месяц с хотя бы одним товаром clothing.
    public static void printOrders(List<Order> orders) {
        LocalDate today = LocalDate.now();
        List<Order> selected = orders.stream()
                .filter(o -> inPeriod(o.getOrderDate(), today.minusMonths(1), today))
                .filter(o -> o.getItems().stream()
                        .anyMatch(i -> i.getCategory().equals("clothing")))
                .collect(Collectors.toList());

        double total = selected.stream().mapToDouble(Order::getTotal).sum();
        System.out.println("Общая стоимость: " + total);

        Map<String, List<Order>> groups = selected.stream()
                .collect(Collectors.groupingBy(Order::getCustomer));
        groups.entrySet().stream().forEach(e ->
                System.out.println(e.getKey() + ": " + e.getValue()));
    }

    // 4. Товары в наличии дороже 50, сортировка по остатку.
    public static List<String> availableProducts(List<Product> products) {
        return products.stream()
                .filter(p -> p.getPrice() > 50)
                .filter(p -> p.getQuantity() > 0)
                .sorted(Comparator.comparingInt(Product::getQuantity))
                .map(Product::getName)
                .collect(Collectors.toList());
    }

    // 5. Сначала отбираем клиентов, затем увеличиваем суммы покупок.
    public static List<String> customerEmails(List<Customer> customers) {
        LocalDate today = LocalDate.now();
        return customers.stream()
                .filter(c -> c.getPurchases().stream()
                        .filter(p -> inPeriod(p.getDate(), today.minusMonths(1), today))
                        .mapToDouble(Purchase::getAmount).sum() > 1000)
                .map(c -> {
                    c.getPurchases().stream()
                            .filter(p -> p.getCategory().equals("electronics"))
                            .filter(p -> inPeriod(p.getDate(), today.minusWeeks(2), today))
                            .forEach(p -> p.setAmount(p.getAmount() * 1.10));
                    return c;
                })
                .sorted(Comparator.comparingInt((Customer c) -> c.getPurchases().size())
                        .reversed())
                .map(Customer::getEmail)
                .collect(Collectors.toList());
    }

    private static boolean inPeriod(LocalDate date, LocalDate start, LocalDate end) {
        return !date.isBefore(start) && !date.isAfter(end);
    }
}
