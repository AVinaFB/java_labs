package ru.bmstu.web.service;

import ru.bmstu.domain.Employee;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {
    private final List<Employee> employees = new ArrayList<>();
    private int nextId = 1;

    public EmployeeService() {
        add(new Employee("Анна", 22, "IT", 60000));
    }

    public synchronized List<Employee> getAll() {
        return new ArrayList<>(employees);
    }

    public synchronized Employee getById(int id) {
        for (Employee item : employees) {
            if (item.getId() == id) {
                return item;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Объект не найден");
    }

    public synchronized Employee add(Employee item) {
        item.setId(nextId++);
        employees.add(item);
        return item;
    }

    public synchronized Employee update(int id, Employee item) {
        Employee oldItem = getById(id);
        int index = employees.indexOf(oldItem);
        item.setId(id);
        employees.set(index, item);
        return item;
    }

    public synchronized void delete(int id) {
        employees.remove(getById(id));
    }
}
