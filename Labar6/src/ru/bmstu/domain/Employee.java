package ru.bmstu.domain;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    private int id;
    private String name;
    private int age;
    private String department;
    private double salary;

    // Сохраняем старый конструктор для ЛР №4.
    public Employee(String name, int age, String department, double salary) {
        this(0, name, age, department, salary);
    }
}
